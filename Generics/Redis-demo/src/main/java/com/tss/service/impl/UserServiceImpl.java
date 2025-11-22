package com.tss.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import com.tss.entity.User;
import com.tss.repository.UserRepository;
import com.tss.service.UserService;

import java.util.concurrent.TimeUnit;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository repo;

    @Autowired
    private RedisTemplate<String, Object> redisTemplate;

    private static final String KEY = "USER_";
    private static final long TTL = 10; // cache expires in 10 minutes

    @Override
    public User createUser(User user) {
        User saved = repo.save(user);

        // Store in Redis with TTL
        redisTemplate.opsForValue().set(
                KEY + saved.getId(),
                saved,
                TTL,
                TimeUnit.MINUTES
        );

        return saved;
    }

    @Override
    public User getUser(Long id) {

        // 1. Check Redis first
        User cached = (User) redisTemplate.opsForValue().get(KEY + id);
        if (cached != null) {
            System.out.println("Cache Hit");
            return cached;
        }

        // 2. Get from DB
        User dbUser = repo.findById(id).orElse(null);

        // 3. Insert into cache + TTL
        if (dbUser != null) {
            redisTemplate.opsForValue().set(
                    KEY + id,
                    dbUser,
                    TTL,
                    TimeUnit.MINUTES
            );
        }

        return dbUser;
    }
}
