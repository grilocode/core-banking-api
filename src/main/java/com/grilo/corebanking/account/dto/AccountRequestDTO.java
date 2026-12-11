package com.grilo.corebanking.account.dto;

import com.grilo.corebanking.account.enums.AccountType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record AccountRequestDTO(
        @NotNull(message = "O ID do cliente é obrigatório")
        Long customerId,

        @NotBlank(message = "A senha é obrigatória")
        @Size(min = 6, max = 6, message = "A senha deve conter exatamente 6 caracteres")
        String password,

        @NotNull(message = "O tipo da conta é obrigatório")
        AccountType type
) {}
