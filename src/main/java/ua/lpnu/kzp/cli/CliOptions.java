package ua.lpnu.kzp.cli;

import java.nio.file.Path;
import java.util.Optional;

/**
 * Record holding parsed command line options.
 *
 * @param help    true if help requested
 * @param version true if version requested
 * @param input   path to input file
 * @param output  path to output file
 */
public record CliOptions(
        boolean help,
        boolean version,
        Optional<Path> input,
        Optional<Path> output
) {
}
