package ua.lpnu.kzp;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class FileReportTest {

    @TempDir
    Path tempDir;

    @Test
    void testProcessValidFile() throws IOException {
        Path input = tempDir.resolve("input.csv");
        // dayOfWeek;subject;room;durationMin;studentsCount
        String content = "Monday;Subject 1;101;90;30\n" +
                         "Tuesday;Subject 2;202;45;25";
        Files.write(input, content.getBytes(StandardCharsets.UTF_8));

        FileReport report = new FileReport();
        report.process(input);

        assertEquals(2, report.getValidCount());
        assertEquals(135, report.getTotalDurationMin());
        assertEquals(101, report.getMinRoom());
        assertEquals(90, report.getMaxDurationMin());
        assertTrue(report.getErrors().isEmpty());
    }

    @Test
    void testProcessInvalidLines() throws IOException {
        Path input = tempDir.resolve("input.csv");
        // dayOfWeek;subject;room;durationMin;studentsCount
        String content = "Day;Valid;100;60;20\n" +
                         "Invalid Fields;Subject;Day\n" + // 3 fields
                         "Day;;101;90;20\n" + // Empty subject
                         "Day;Invalid Room;abc;90;20\n" +
                         "Day;Negative Duration;102;-10;20";
        Files.write(input, content.getBytes(StandardCharsets.UTF_8));

        FileReport report = new FileReport();
        report.process(input);

        assertEquals(1, report.getValidCount());
        List<String> errors = report.getErrors();
        assertEquals(4, errors.size());
        assertTrue(errors.get(0).contains("Expected 5 fields"));
        assertTrue(errors.get(1).contains("Subject cannot be empty"));
        assertTrue(errors.get(2).contains("Invalid number format in CSV"));
        assertTrue(errors.get(3).contains("Duration must be positive"));
    }

    @Test
    void testSaveReport() throws IOException {
        Path input = tempDir.resolve("input.csv");
        Files.write(input, "Day;Sub;10;20;5".getBytes(StandardCharsets.UTF_8));

        FileReport report = new FileReport();
        report.process(input);

        Path output = tempDir.resolve("report.txt");
        report.saveReport(output);

        assertTrue(Files.exists(output));
        String reportContent = Files.readString(output, StandardCharsets.UTF_8);
        assertTrue(reportContent.contains("Valid records: 1"));
        assertTrue(reportContent.contains("Total duration (min): 20"));
        assertTrue(reportContent.contains("Minimum room number: 10"));
        assertTrue(reportContent.contains("Maximum duration (min): 20"));
    }
}
