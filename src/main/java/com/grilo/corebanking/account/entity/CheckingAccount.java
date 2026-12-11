package com.grilo.corebanking.account.entity;

import com.grilo.corebanking.customer.entity.Customer;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import jakarta.validation.constraints.NotNull;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Entity
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@DiscriminatorValue("CHECKING")
public class CheckingAccount extends Account {

    @NotNull
    private BigDecimal overdraftLimit = new BigDecimal("100.0");

    public CheckingAccount(
            String accountNumber,
            String branch,
            String password,
            Customer customer
    ) {
        super(accountNumber, branch, password, customer);
    }

    public BigDecimal checkAvailableBalance() {
        return getBalance().add(overdraftLimit);
    }
}