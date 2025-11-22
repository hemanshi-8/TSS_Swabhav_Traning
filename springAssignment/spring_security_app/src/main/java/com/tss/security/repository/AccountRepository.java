package com.tss.security.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.tss.security.entity.Account;

public interface AccountRepository extends JpaRepository<Account, Integer> {

}
