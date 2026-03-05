package com.oceanview.resort.dao;

import com.oceanview.resort.model.User;
import com.oceanview.resort.util.PasswordUtil;
import com.oceanview.resort.util.StoragePath;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.locks.ReentrantLock;
import java.util.stream.Stream;

/**
 * User storage in a text file: one line per user, format username|passwordHash.
 */
public class FileUserRepository implements UserRepository {
    private static final String DELIM = "|";
    private static final ReentrantLock LOCK = new ReentrantLock();

    @Override
    public User findByUsername(String username) {
        if (username == null || username.isBlank()) {
            return null;
        }
        String normalized = username.trim();
        LOCK.lock();
        try {
            List<User> all = readAll();
            return all.stream()
                    .filter(u -> normalized.equalsIgnoreCase(u.getUsername()))
                    .findFirst()
                    .orElse(null);
        } catch (IOException e) {
            throw new IllegalStateException("Failed to read users", e);
        } finally {
            LOCK.unlock();
        }
    }

    @Override
    public void save(User user) {
        if (user == null || user.getUsername() == null || user.getUsername().isBlank()) {
            return;
        }
        LOCK.lock();
        try {
            StoragePath.ensureDataDir();
            List<User> all = readAll();
            String uname = user.getUsername().trim();
            all.removeIf(u -> u.getUsername().equalsIgnoreCase(uname));
            all.add(new User(uname, user.getPasswordHash()));
            writeAll(all);
        } catch (IOException e) {
            throw new IllegalStateException("Failed to save user", e);
        } finally {
            LOCK.unlock();
        }
    }

    private List<User> readAll() throws IOException {
        Path file = StoragePath.getUsersFile();
        if (!Files.exists(file)) {
            return new ArrayList<>();
        }
        List<User> list = new ArrayList<>();
        try (Stream<String> lines = Files.lines(file)) {
            lines.forEach(line -> {
                String[] parts = line.split("\\" + DELIM, 2);
                if (parts.length >= 2) {
                    list.add(new User(parts[0].trim(), parts[1].trim()));
                }
            });
        }
        return list;
    }

    private void writeAll(List<User> all) throws IOException {
        Path file = StoragePath.getUsersFile();
        StringBuilder sb = new StringBuilder();
        for (User u : all) {
            sb.append(escape(u.getUsername())).append(DELIM).append(u.getPasswordHash()).append("\n");
        }
        Files.writeString(file, sb.toString(), StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING, StandardOpenOption.WRITE);
    }

    private static String escape(String s) {
        return s == null ? "" : s.replace(DELIM, "").trim();
    }

    /**
     * Ensures at least one default user exists (admin / admin).
     */
    public void ensureDefaultUser() {
        if (findByUsername("admin") == null) {
            User admin = new User("admin", PasswordUtil.hash("admin"));
            save(admin);
        }
    }
}
