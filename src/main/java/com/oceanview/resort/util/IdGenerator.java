package com.oceanview.resort.util;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.concurrent.locks.ReentrantLock;

/**
 * Generates unique reservation numbers using a file-based counter.
 */
public final class IdGenerator {
    private static final ReentrantLock LOCK = new ReentrantLock();
    private static final String PREFIX = "RES-";
    private static final int INITIAL = 1000;

    private IdGenerator() {
    }

    /**
     * Returns next reservation number (e.g. RES-1000, RES-1001).
     */
    public static String nextReservationNumber() {
        LOCK.lock();
        try {
            StoragePath.ensureDataDir();
            Path file = StoragePath.getNextIdFile();
            long next = INITIAL;
            if (Files.exists(file)) {
                String content = Files.readString(file).trim();
                if (!content.isEmpty()) {
                    next = Long.parseLong(content) + 1;
                }
            }
            Files.writeString(file, String.valueOf(next), StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING, StandardOpenOption.WRITE);
            return PREFIX + next;
        } catch (IOException | NumberFormatException e) {
            throw new IllegalStateException("Failed to generate reservation number", e);
        } finally {
            LOCK.unlock();
        }
    }
}
