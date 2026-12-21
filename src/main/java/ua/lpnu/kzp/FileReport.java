package ua.lpnu.kzp;

import ua.lpnu.kzp.model.Lesson;
import ua.lpnu.kzp.model.ScheduleSummary;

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
                try {
                    Lesson lesson = Lesson.fromCsv(line);
                    updateStats(lesson);
                } catch (IllegalArgumentException e) {
                    errors.add(String.format(Locale.ROOT, "Line %d: %s", lineNumber, e.getMessage()));
                }
            }
        }
    }

    private void updateStats(Lesson lesson) {
        validCount++;
        totalDurationMin += lesson.durationMin();
        if (lesson.room() < minRoom) {
            minRoom = lesson.room();
        }
        if (lesson.durationMin() > maxDurationMin) {
            maxDurationMin = lesson.durationMin();
        }
    }

    /**
     * Saves the report to the specified output file and also prints it to the console.
     *
     * @param outputPath path to the output report file
     * @throws IOException if an I/O error occurs
     */
    public void saveReport(Path outputPath) throws IOException {
        Path parent = outputPath.getParent();
        if (parent != null && !Files.exists(parent)) {
            Files.createDirectories(parent);
        }

        ScheduleSummary summary = getSummary();
        String reportText = formatReport(summary);

        // Output to console
        System.out.print(reportText);

        // Output to file
        try (BufferedWriter writer = Files.newBufferedWriter(outputPath, StandardCharsets.UTF_8)) {
            writer.write(reportText);
        }
    }

    private String formatReport(ScheduleSummary summary) {
        StringBuilder sb = new StringBuilder();
        sb.append(String.format(Locale.ROOT, "Valid records: %d%n", summary.validCount()));
        sb.append(String.format(Locale.ROOT, "Total duration (min): %d%n", summary.totalDurationMin()));
        sb.append(String.format(Locale.ROOT, "Minimum room number: %d%n", summary.minRoom()));
        sb.append(String.format(Locale.ROOT, "Maximum duration (min): %d%n", summary.maxDurationMin()));

        if (!errors.isEmpty()) {
            sb.append(String.format(Locale.ROOT, "%nErrors found:%n"));
            for (String error : errors) {
                sb.append(String.format(Locale.ROOT, "%s%n", error));
            }
        }
        return sb.toString();
    }

    /**
     * Returns the summary statistics.
     *
     * @return ScheduleSummary object
     */
    public ScheduleSummary getSummary() {
        int actualMinRoom = (validCount == 0) ? 0 : minRoom;
        int actualMaxDuration = (validCount == 0) ? 0 : maxDurationMin;
        return new ScheduleSummary(validCount, totalDurationMin, actualMinRoom, actualMaxDuration);
    }

    // Getters for testing
    public int getValidCount() { return validCount; }
    public long getTotalDurationMin() { return totalDurationMin; }
    public int getMinRoom() { return validCount == 0 ? 0 : minRoom; }
    public int getMaxDurationMin() { return maxDurationMin; }
    public List<String> getErrors() { return new ArrayList<>(errors); }
}
