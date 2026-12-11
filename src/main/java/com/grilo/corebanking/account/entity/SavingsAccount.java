package com.grilo.corebanking.account.entity;

import com.grilo.corebanking.customer.entity.Customer;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import jakarta.validation.constraints.NotNull;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.math.RoundingMode;

@Entity
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@DiscriminatorValue("SAVINGS")
public class SavingsAccount extends Account {

    @NotNull
    private BigDecimal interestRate = new BigDecimal("0.01");

    public SavingsAccount(
            String accountNumber,
            String branch,
            String password,
            Customer customer
    ) {
        super(accountNumber, branch, password, customer);
    }

    public BigDecimal calculateYield() {
        return getBalance()
                .multiply(interestRate)
                .setScale(2, RoundingMode.HALF_UP);
    }
}