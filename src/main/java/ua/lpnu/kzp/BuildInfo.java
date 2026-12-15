package ua.lpnu.kzp;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

/**
 * Provides access to build information such as version and build number.
 */
public final class BuildInfo {
    private static final String VERSION;
    private static final String BUILD;

    static {
        Properties props = new Properties();
        try (InputStream is = BuildInfo.class.getResourceAsStream("/version.properties")) {
            if (is != null) {
                props.load(is);
            }
        } catch (IOException e) {
            // Fallback if file is missing or unreadable
        }
        VERSION = props.getProperty("version", "unknown");
        BUILD = props.getProperty("build", "local");
    }

    private BuildInfo() {
        // Utility class
    }

    /**
     * Gets the application version and build number.
     *
     * @return version string in format "version+build"
     */
    public static String getFullVersion() {
        return VERSION + "+" + BUILD;
    }
}
