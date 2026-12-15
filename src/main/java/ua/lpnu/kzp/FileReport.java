package ua.lpnu.kzp;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/**
 * Handles CSV file processing and report generation for class schedules.
 */
public class FileReport {

    private int validCount = 0;
    private long totalDurationMin = 0;
    private int minRoom = Integer.MAX_VALUE;
    private int maxDurationMin = 0;
    private final List<String> errors = new ArrayList<>();

    /**
     * Processes the input CSV file.
     *
     * @param inputPath path to the input CSV file
     * @throws IOException if an I/O error occurs
     */
    public void process(Path inputPath) throws IOException {
        try (BufferedReader reader = Files.newBufferedReader(inputPath, StandardCharsets.UTF_8)) {
            String line;
            int lineNumber = 0;
            while ((line = reader.readLine()) != null) {
                lineNumber++;
                if (line.isBlank()) {
                    continue;
                }
                parseLine(line, lineNumber);
            }
        }
    }

    private void parseLine(String line, int lineNumber) {
        String[] fields = line.split(";", -1);
        if (fields.length != 5) {
            errors.add(String.format(Locale.ROOT, "Line %d: Expected 5 fields, found %d", lineNumber, fields.length));
            return;
        }

        String subject = fields[0].trim();
        String teacher = fields[1].trim();
        String day = fields[2].trim();
        String roomStr = fields[3].trim();
        String durationStr = fields[4].trim();

        if (subject.isEmpty()) {
            errors.add(String.format(Locale.ROOT, "Line %d: Subject is empty", lineNumber));
            return;
        }
        if (teacher.isEmpty()) {
            errors.add(String.format(Locale.ROOT, "Line %d: Teacher is empty", lineNumber));
            return;
        }
        if (day.isEmpty()) {
            errors.add(String.format(Locale.ROOT, "Line %d: Day is empty", lineNumber));
            return;
        }

        int room;
        try {
            room = Integer.parseInt(roomStr);
            if (room <= 0) {
                errors.add(String.format(Locale.ROOT, "Line %d: Room must be positive (found %d)", lineNumber, room));
                return;
            }
        } catch (NumberFormatException e) {
            errors.add(String.format(Locale.ROOT, "Line %d: Invalid room format '%s'", lineNumber, roomStr));
            return;
        }

        int duration;
        try {
            duration = Integer.parseInt(durationStr);
            if (duration <= 0) {
                errors.add(String.format(Locale.ROOT, "Line %d: Duration must be positive (found %d)", lineNumber, duration));
                return;
            }
        } catch (NumberFormatException e) {
            errors.add(String.format(Locale.ROOT, "Line %d: Invalid duration format '%s'", lineNumber, durationStr));
            return;
        }

        // Record is valid
        validCount++;
        totalDurationMin += duration;
        if (room < minRoom) {
            minRoom = room;
        }
        if (duration > maxDurationMin) {
            maxDurationMin = duration;
        }
    }

    /**
     * Saves the report to the specified output file.
     *
     * @param outputPath path to the output report file
     * @throws IOException if an I/O error occurs
     */
    public void saveReport(Path outputPath) throws IOException {
        Path parent = outputPath.getParent();
        if (parent != null && !Files.exists(parent)) {
            Files.createDirectories(parent);
        }

        try (BufferedWriter writer = Files.newBufferedWriter(outputPath, StandardCharsets.UTF_8)) {
            int actualMinRoom = (validCount == 0) ? 0 : minRoom;
            int actualMaxDuration = (validCount == 0) ? 0 : maxDurationMin;

            writer.write(String.format(Locale.ROOT, "Valid records: %d%n", validCount));
            writer.write(String.format(Locale.ROOT, "Total duration (min): %d%n", totalDurationMin));
            writer.write(String.format(Locale.ROOT, "Minimum room number: %d%n", actualMinRoom));
            writer.write(String.format(Locale.ROOT, "Maximum duration (min): %d%n", actualMaxDuration));

            if (!errors.isEmpty()) {
                writer.write(String.format(Locale.ROOT, "%nErrors found:%n"));
                for (String error : errors) {
                    writer.write(error);
                    writer.write(System.lineSeparator());
                }
            }
        }
    }

    // Getters for testing
    public int getValidCount() { return validCount; }
    public long getTotalDurationMin() { return totalDurationMin; }
    public int getMinRoom() { return validCount == 0 ? 0 : minRoom; }
    public int getMaxDurationMin() { return maxDurationMin; }
    public List<String> getErrors() { return new ArrayList<>(errors); }
}
