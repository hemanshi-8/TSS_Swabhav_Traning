package com.tss.security.service;

import java.util.List;

import com.tss.security.dto.AccountRequestDto;
import com.tss.security.dto.AccountResponseDto;

public interface AccountService {

	AccountResponseDto addAccount(AccountRequestDto requestDto);
    List<AccountResponseDto> getAllAccounts();
    AccountResponseDto getAccountById(int accId);
    AccountResponseDto disableAccount(int accId);
    AccountResponseDto enableAccount(int accId);
	
}
