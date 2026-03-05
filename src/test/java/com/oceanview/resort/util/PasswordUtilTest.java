package com.oceanview.resort.util;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PasswordUtilTest {

    @Test
    void hash_null_returnsNull() {
        assertNull(PasswordUtil.hash(null));
    }

    @Test
    void hash_sameInput_sameOutput() {
        String password = "admin";
        assertEquals(PasswordUtil.hash(password), PasswordUtil.hash(password));
    }

    @Test
    void hash_differentInput_differentOutput() {
        String hash1 = PasswordUtil.hash("admin");
        String hash2 = PasswordUtil.hash("other");
        assertNotEquals(hash1, hash2);
    }

    @Test
    void hash_returnsHexString() {
        String hash = PasswordUtil.hash("test");
        assertNotNull(hash);
        assertTrue(hash.matches("[0-9a-f]+"), "Hash should be lowercase hex: " + hash);
    }

    @Test
    void verify_correctPassword_returnsTrue() {
        String password = "secret123";
        String hash = PasswordUtil.hash(password);
        assertTrue(PasswordUtil.verify(password, hash));
    }

    @Test
    void verify_wrongPassword_returnsFalse() {
        String hash = PasswordUtil.hash("correct");
        assertFalse(PasswordUtil.verify("wrong", hash));
    }

    @Test
    void verify_nullPassword_returnsFalse() {
        assertFalse(PasswordUtil.verify(null, "anyhash"));
    }

    @Test
    void verify_nullHash_returnsFalse() {
        assertFalse(PasswordUtil.verify("password", null));
    }

    @Test
    void verify_emptyPassword_returnsFalseWhenHashNotEmpty() {
        String hash = PasswordUtil.hash("x");
        assertFalse(PasswordUtil.verify("", hash));
    }
}
