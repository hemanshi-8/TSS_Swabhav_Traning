package com.tss.security.service;

import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tss.security.dto.AccountRequestDto;
import com.tss.security.dto.AccountResponseDto;
import com.tss.security.entity.Account;
import com.tss.security.exception.AccountNotFoundException;
import com.tss.security.repository.AccountRepository;

@Service
public class AccountServiceImpl implements AccountService {

    @Autowired
    private AccountRepository accountRepository;

    private long generateAccountNumber() {
        return 100000000000L + new Random().nextLong(900000000000L);
    }

    private AccountResponseDto mapToDto(Account account) {
        return new AccountResponseDto(
                account.getAccId(),
                account.getAccNumber(),
                account.getName(),
                account.getBalance(),
                account.isActive()
        );
    }

    @Override
    public AccountResponseDto addAccount(AccountRequestDto requestDto) {
        Account account = new Account();
        account.setAccNumber(generateAccountNumber());
        account.setName(requestDto.getName());
        account.setBalance(requestDto.getBalance());
        account.setActive(true);

        Account saved = accountRepository.save(account);
        return mapToDto(saved);
    }

    @Override
    public List<AccountResponseDto> getAllAccounts() {
        return accountRepository.findAll()
                .stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    @Override
    public AccountResponseDto getAccountById(int accId) {
        Account account = accountRepository.findById(accId)
                .orElseThrow(() -> new AccountNotFoundException("Account with ID " + accId + " not found"));
        return mapToDto(account);
    }


    @Override
    public AccountResponseDto disableAccount(int accId) {
        Account account = accountRepository.findById(accId)
                .orElseThrow(() -> new AccountNotFoundException("Account with ID " + accId + " not found"));
        account.setActive(false);
        Account updated = accountRepository.save(account);
        return mapToDto(updated);
    }
    
    @Override
    public AccountResponseDto enableAccount(int accId) {
        Account account = accountRepository.findById(accId)
                .orElseThrow(() -> new AccountNotFoundException("Account with ID " + accId + " not found"));
        account.setActive(true);
        Account updated = accountRepository.save(account);
        return mapToDto(updated);
    }

}
