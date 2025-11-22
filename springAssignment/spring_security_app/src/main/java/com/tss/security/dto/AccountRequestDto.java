package com.tss.security.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AccountRequestDto {
	@NotBlank(message = "Name is required")
    private String name;

    @NotNull(message = "Balance is required")
    @Min(value = 0, message = "Balance must be >= 0")
    private Double balance;
}