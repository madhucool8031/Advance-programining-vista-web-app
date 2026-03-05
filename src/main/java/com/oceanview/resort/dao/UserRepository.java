package com.oceanview.resort.dao;

import com.oceanview.resort.model.User;

/**
 * Data access for users (authentication).
 */
public interface UserRepository {

    User findByUsername(String username);

    void save(User user);
}
