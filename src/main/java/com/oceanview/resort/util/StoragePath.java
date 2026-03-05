package com.oceanview.resort.util;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

/**
 * Base path for text-file storage (Option A). Uses user.home if not overridden.
 */
public final class StoragePath {
    private static final String DIR_NAME = ".oceanview-resort";
    private static final String DEFAULT_BASE = System.getProperty("user.home") + File.separator + DIR_NAME;

    private StoragePath() {
    }

    public static String getBasePath() {
        String override = System.getProperty("oceanview.storage.path");
        return override != null && !override.isBlank() ? override.trim() : DEFAULT_BASE;
    }

    public static Path getBasePathAsPath() {
        return Paths.get(getBasePath());
    }

    public static Path getReservationsFile() {
        return getBasePathAsPath().resolve("reservations.txt");
    }

    public static Path getUsersFile() {
        return getBasePathAsPath().resolve("users.txt");
    }

    public static Path getNextIdFile() {
        return getBasePathAsPath().resolve("next-reservation-id.txt");
    }

    /**
     * Ensures the data directory exists.
     */
    public static void ensureDataDir() {
        try {
            Path base = getBasePathAsPath();
            if (!Files.isDirectory(base)) {
                Files.createDirectories(base);
            }
        } catch (Exception e) {
            throw new IllegalStateException("Could not create storage directory: " + getBasePath(), e);
        }
    }
}
