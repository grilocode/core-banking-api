package com.grilo.corebanking.customer.dto.response;

import java.time.LocalDate;
import java.time.LocalDateTime;

public record CustomerResponseDTO (
        Long id,
        String name,
        String phone,
        String email,
        LocalDate birthDate,
        LocalDateTime created
) {}