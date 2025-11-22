package com.tss.security.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AccountResponseDto {
    private int accId;
    private long accNumber;
    private String name;
    private double balance;
    private boolean isActive;
}