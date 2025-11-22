package com.tss.service;

import com.tss.entity.User;

public interface UserService {
    User createUser(User user);
    User getUser(Long id);
}
