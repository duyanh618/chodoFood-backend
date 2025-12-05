package com.chodofood.service;

import com.chodofood.entity.User;

public interface UserService {
    User register(User user);
    User login(String username, String password);
    User getById(Long id);
}
