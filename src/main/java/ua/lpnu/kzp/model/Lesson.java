package ua.lpnu.kzp.model;

import java.util.Locale;

/**
 * Represents a single lesson in the schedule (Variant 3).
 * Immutable class with invariant validation in the constructor.
 */
public final class Lesson {
    private final String dayOfWeek;
    private final String subject;
    private final int room;
    private final int durationMin;
    private final int studentsCount;

    /**
     * Constructor for Lesson.
     *
     * @param dayOfWeek     day of the week (non-empty)
     * @param subject       subject name (non-empty)
     * @param room          room number (positive)
     * @param durationMin   duration in minutes (positive)
     * @param studentsCount number of students (non-negative)
     * @throws IllegalArgumentException if invariants are violated
     */
    public Lesson(String dayOfWeek, String subject, int room, int durationMin, int studentsCount) {
        if (dayOfWeek == null || dayOfWeek.isBlank()) {
            throw new IllegalArgumentException("Day of week cannot be empty");
        }
        if (subject == null || subject.isBlank()) {
            throw new IllegalArgumentException("Subject cannot be empty");
        }
        if (room <= 0) {
            throw new IllegalArgumentException("Room must be positive");
        }
        if (durationMin <= 0) {
            throw new IllegalArgumentException("Duration must be positive");
        }
        if (studentsCount < 0) {
            throw new IllegalArgumentException("Students count cannot be negative");
        }

        this.dayOfWeek = dayOfWeek.trim();
        this.subject = subject.trim();
        this.room = room;
        this.durationMin = durationMin;
        this.studentsCount = studentsCount;
    }

    /**
     * Creates a Lesson from a CSV line.
     * Format: dayOfWeek;subject;room;durationMin;studentsCount
     *
     * @param line the CSV line to parse
     * @return a new Lesson instance
     * @throws IllegalArgumentException if the format is invalid or values are out of bounds
     */
    public static Lesson fromCsv(String line) {
        String[] fields = line.split(";", -1);
        if (fields.length != 5) {
            throw new IllegalArgumentException("Expected 5 fields, found " + fields.length);
        }

        try {
            String dayOfWeek = fields[0].trim();
            String subject = fields[1].trim();
            int room = Integer.parseInt(fields[2].trim());
            int durationMin = Integer.parseInt(fields[3].trim());
            int studentsCount = Integer.parseInt(fields[4].trim());

            return new Lesson(dayOfWeek, subject, room, durationMin, studentsCount);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Invalid number format in CSV", e);
        }
    }

    // Getters
    public String dayOfWeek() { return dayOfWeek; }
    public String subject() { return subject; }
    public int room() { return room; }
    public int durationMin() { return durationMin; }
    public int studentsCount() { return studentsCount; }

    @Override
    public String toString() {
        return String.format(Locale.ROOT, "Lesson[dayOfWeek=%s, subject=%s, room=%d, durationMin=%d, studentsCount=%d]",
                dayOfWeek, subject, room, durationMin, studentsCount);
    }
}
