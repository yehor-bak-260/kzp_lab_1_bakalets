package ua.lpnu.kzp.controller;

import ua.lpnu.kzp.FileReport;
import ua.lpnu.kzp.cli.CliOptions;
import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;

/**
 * Controller for managing the schedule report generation.
 */
public class ScheduleController {

    /**
     * Executes the report generation process based on provided CLI options.
     *
     * @param options CLI options
     * @throws IOException if an I/O error occurs
     */
    public void run(CliOptions options) throws IOException {
        Path inputPath = options.input().orElse(Paths.get("data/input.csv"));
        Path outputPath = options.output().orElse(Paths.get("out/report.txt"));

        FileReport report = new FileReport();
        report.process(inputPath);
        report.saveReport(outputPath);

        System.out.println("Report generated successfully to " + outputPath);
    }
}
