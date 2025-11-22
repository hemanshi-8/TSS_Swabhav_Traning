package com.tss.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.tss.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {
}
