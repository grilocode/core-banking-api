package com.grilo.corebanking.account.factory;

import com.grilo.corebanking.account.entity.Account;
import com.grilo.corebanking.account.entity.CheckingAccount;
import com.grilo.corebanking.account.entity.SavingsAccount;
import com.grilo.corebanking.account.enums.AccountType;
import com.grilo.corebanking.customer.entity.Customer;
import org.springframework.stereotype.Component;

@Component
public class AccountFactory {

    public Account create(
            AccountType type,
            String accountNumber,
            String branch,
            String password,
            Customer customer
    ) {
        return switch (type) {
            case CHECKING -> new CheckingAccount(accountNumber, branch, password, customer);
            case SAVINGS -> new SavingsAccount(accountNumber, branch, password, customer);
        };
    }
}