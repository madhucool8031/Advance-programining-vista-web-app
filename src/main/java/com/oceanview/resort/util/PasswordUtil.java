package com.oceanview.resort.util;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/**
 * Password hashing (SHA-256 with salt). No external crypto dependency.
 * Uses Java 11 compatible hex encoding (no HexFormat).
 */
public final class PasswordUtil {
    private static final String SALT = "OceanViewResortSalt2024";
    private static final String ALGORITHM = "SHA-256";

    private PasswordUtil() {
    }

    private static String bytesToHex(byte[] bytes) {
        StringBuilder sb = new StringBuilder(bytes.length * 2);
        for (byte b : bytes) {
            sb.append(String.format("%02x", b & 0xff));
        }
        return sb.toString();
    }

    public static String hash(String plainPassword) {
        if (plainPassword == null) {
            return null;
        }
        try {
            MessageDigest md = MessageDigest.getInstance(ALGORITHM);
            byte[] input = (SALT + plainPassword).getBytes(StandardCharsets.UTF_8);
            byte[] hash = md.digest(input);
            return bytesToHex(hash);
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException(ALGORITHM + " not available", e);
        }
    }

    public static boolean verify(String plainPassword, String storedHash) {
        if (plainPassword == null || storedHash == null) {
            return false;
        }
        return hash(plainPassword).equals(storedHash);
    }
}
