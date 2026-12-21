package ua.lpnu.kzp;

import ua.lpnu.kzp.cli.CliParser;
import ua.lpnu.kzp.cli.CliOptions;
import ua.lpnu.kzp.controller.ScheduleController;

/**
 * Main entry point for the application.
 */
public class Main {

    /**
     * Entry point.
     *
     * @param args command line arguments
     */
    public static void main(String[] args) {
        CliParser parser = new CliParser();
        try {
            CliOptions options = parser.parse(args);

            if (options.help()) {
                parser.printHelp();
                return;
            }

            if (options.version()) {
                System.out.println(BuildInfo.getFullVersion());
                return;
            }

            ScheduleController controller = new ScheduleController();
            controller.run(options);

        } catch (IllegalArgumentException e) {
            System.err.println("Invalid arguments: " + e.getMessage());
            System.exit(1);
        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
            System.exit(1);
        }
    }
}
