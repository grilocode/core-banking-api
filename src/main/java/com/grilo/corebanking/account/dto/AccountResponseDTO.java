package com.grilo.corebanking.account.dto;

import com.grilo.corebanking.account.enums.AccountType;

import java.math.BigDecimal;

public record AccountResponseDTO(
        Long customerId,
        String accountNumber,
        String branch,
        BigDecimal balance,
        AccountType type
) {}
