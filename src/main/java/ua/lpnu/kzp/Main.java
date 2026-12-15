package ua.lpnu.kzp;

import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;

/**
 * Main class to run the Schedule management application.
 */
public class Main {

    /**
     * Entry point.
     *
     * @param args command line arguments
     */
    public static void main(String[] args) {
        Path inputPath = Paths.get("data/input.csv");
        Path outputPath = Paths.get("out/report.txt");

        for (int i = 0; i < args.length; i++) {
            if ("--help".equals(args[i])) {
                printHelp();
                return;
            } else if ("--version".equals(args[i])) {
                System.out.println(BuildInfo.getFullVersion());
                return;
            } else if ("--input".equals(args[i]) && i + 1 < args.length) {
                inputPath = Paths.get(args[++i]);
            } else if ("--output".equals(args[i]) && i + 1 < args.length) {
                outputPath = Paths.get(args[++i]);
            }
        }

        try {
            FileReport report = new FileReport();
            report.process(inputPath);
            report.saveReport(outputPath);
            System.out.println("Report generated successfully to " + outputPath);
        } catch (IOException e) {
            System.err.println("Error processing files: " + e.getMessage());
        }
    }

    private static void printHelp() {
        System.out.println("Usage: java -jar lab01.jar [options]");
        System.out.println("Options:");
        System.out.println("  --help            Print this help message");
        System.out.println("  --version         Print application version");
        System.out.println("  --input <file>    Path to input CSV file (default: data/input.csv)");
        System.out.println("  --output <file>   Path to output report file (default: out/report.txt)");
    }
}
