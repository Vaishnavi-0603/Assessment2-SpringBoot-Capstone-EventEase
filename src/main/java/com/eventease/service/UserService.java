package com.eventease.service;

import com.eventease.domain.User;

public interface UserService {
    User createUser(User user);
    User getUserById(Long id);
}
