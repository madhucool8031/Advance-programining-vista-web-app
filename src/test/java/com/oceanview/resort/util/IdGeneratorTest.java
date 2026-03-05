package com.oceanview.resort.util;

import com.oceanview.resort.model.Reservation;
import com.oceanview.resort.model.RoomType;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.io.TempDir;

import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

class IdGeneratorTest {

    private String originalStoragePath;

    @BeforeEach
    void setUp(@TempDir Path tempDir) {
        originalStoragePath = System.getProperty("oceanview.storage.path");
        System.setProperty("oceanview.storage.path", tempDir.toString());
    }

    @AfterEach
    void tearDown() {
        if (originalStoragePath != null) {
            System.setProperty("oceanview.storage.path", originalStoragePath);
        } else {
            System.clearProperty("oceanview.storage.path");
        }
    }

    @Test
    void firstCall_returnsRes1000() {
        String id = IdGenerator.nextReservationNumber();
        assertNotNull(id);
        assertTrue(id.startsWith("RES-"));
        assertEquals("RES-1000", id);
    }

    @Test
    void consecutiveCalls_increment() {
        String id1 = IdGenerator.nextReservationNumber();
        String id2 = IdGenerator.nextReservationNumber();
        assertTrue(id1.startsWith("RES-"));
        assertTrue(id2.startsWith("RES-"));
        int num1 = Integer.parseInt(id1.substring(4));
        int num2 = Integer.parseInt(id2.substring(4));
        assertEquals(num1 + 1, num2);
    }

    @Test
    void format_isResPrefixPlusNumber() {
        String id = IdGenerator.nextReservationNumber();
        assertTrue(id.matches("RES-\\d+"));
    }
}
