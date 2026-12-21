package ua.lpnu.kzp.cli;

import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Optional;

/**
 * Parser for command line arguments.
 */
public class CliParser {

    /**
     * Parses command line arguments into CliOptions.
     *
     * @param args command line arguments
     * @return parsed options
     */
    public CliOptions parse(String[] args) {
        boolean help = false;
        boolean version = false;
        Path input = null;
        Path output = null;

        for (int i = 0; i < args.length; i++) {
            switch (args[i]) {
                case "--help":
                    help = true;
                    break;
                case "--version":
                    version = true;
                    break;
                case "--input":
                    if (i + 1 < args.length) {
                        input = Paths.get(args[++i]);
                    } else {
                        throw new IllegalArgumentException("Missing value for --input");
                    }
                    break;
                case "--output":
                    if (i + 1 < args.length) {
                        output = Paths.get(args[++i]);
                    } else {
                        throw new IllegalArgumentException("Missing value for --output");
                    }
                    break;
                default:
                    if (args[i].startsWith("-")) {
                        throw new IllegalArgumentException("Unknown option: " + args[i]);
                    }
            }
        }

        return new CliOptions(help, version, Optional.ofNullable(input), Optional.ofNullable(output));
    }

    /**
     * Prints help message to stdout.
     */
    public void printHelp() {
        System.out.println("Usage: java -jar lab01.jar [options]");
        System.out.println("Options:");
        System.out.println("  --help            Print this help message");
        System.out.println("  --version         Print application version");
        System.out.println("  --input <file>    Path to input CSV file");
        System.out.println("  --output <file>   Path to output report file (default: out/report.txt)");
    }
}
