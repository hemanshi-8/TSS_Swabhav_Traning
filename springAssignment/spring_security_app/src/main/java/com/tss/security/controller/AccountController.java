package com.tss.security.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tss.security.dto.AccountRequestDto;
import com.tss.security.dto.AccountResponseDto;
import com.tss.security.service.AccountService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/accounts")
public class AccountController {

    @Autowired
    private AccountService accountService;

    @PostMapping("/add")
    public ResponseEntity<AccountResponseDto> addAccount(@Valid @RequestBody AccountRequestDto requestDto) {
        return ResponseEntity.ok(accountService.addAccount(requestDto));
    }

    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<AccountResponseDto>> getAllAccounts() {
        return ResponseEntity.ok(accountService.getAllAccounts());
    }

    @GetMapping("/{id}")
    public ResponseEntity<AccountResponseDto> getAccountById(@PathVariable("id") int id) {
        return ResponseEntity.ok(accountService.getAccountById(id));
    }

    @PutMapping("/{id}/disable")
    public ResponseEntity<AccountResponseDto> disableAccount(@PathVariable("id") int id) {
        return ResponseEntity.ok(accountService.disableAccount(id));
    }
    
    @PutMapping("/{id}/enable")
    public ResponseEntity<AccountResponseDto> enableAccount(@PathVariable("id") int id) {
        return ResponseEntity.ok(accountService.enableAccount(id));
    }

}
