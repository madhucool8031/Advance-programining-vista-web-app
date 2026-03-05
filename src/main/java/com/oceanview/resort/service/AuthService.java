package com.oceanview.resort.service;

import com.oceanview.resort.dao.UserRepository;
import com.oceanview.resort.dao.FileUserRepository;
import com.oceanview.resort.model.User;
import com.oceanview.resort.util.PasswordUtil;

/**
 * Validates credentials and manages default user bootstrap.
 */
public class AuthService {
    private final UserRepository userRepository;

    public AuthService() {
        this.userRepository = new FileUserRepository();
        ((FileUserRepository) userRepository).ensureDefaultUser();
    }

    public AuthService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    /**
     * Returns true if the given username and password match a stored user.
     */
    public boolean validate(String username, String password) {
        if (username == null || password == null) {
            return false;
        }
        User user = userRepository.findByUsername(username.trim());
        return user != null && PasswordUtil.verify(password, user.getPasswordHash());
    }

    public UserRepository getUserRepository() {
        return userRepository;
    }
}
