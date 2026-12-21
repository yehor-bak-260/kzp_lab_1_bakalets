package ua.lpnu.kzp.cli;

import org.junit.jupiter.api.Test;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class CliParserTest {

    private final CliParser parser = new CliParser();

    @Test
    void testParseHelp() {
        CliOptions options = parser.parse(new String[]{"--help"});
        assertTrue(options.help());
    }

    @Test
    void testParseVersion() {
        CliOptions options = parser.parse(new String[]{"--version"});
        assertTrue(options.version());
    }

    @Test
    void testParseInput() {
        CliOptions options = parser.parse(new String[]{"--input", "in.csv"});
        assertEquals(Optional.of(Paths.get("in.csv")), options.input());
    }

    @Test
    void testParseOutput() {
        CliOptions options = parser.parse(new String[]{"--output", "out.txt"});
        assertEquals(Optional.of(Paths.get("out.txt")), options.output());
    }

    @Test
    void testParseMultiple() {
        CliOptions options = parser.parse(new String[]{"--input", "i.csv", "--output", "o.txt"});
        assertEquals(Optional.of(Paths.get("i.csv")), options.input());
        assertEquals(Optional.of(Paths.get("o.txt")), options.output());
    }

    @Test
    void testParseUnknownOption() {
        assertThrows(IllegalArgumentException.class, () -> parser.parse(new String[]{"--unknown"}));
    }

    @Test
    void testParseMissingValue() {
        assertThrows(IllegalArgumentException.class, () -> parser.parse(new String[]{"--input"}));
    }
}
