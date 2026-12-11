package com.grilo.corebanking.account.mapper;

import com.grilo.corebanking.account.dto.AccountResponseDTO;
import com.grilo.corebanking.account.entity.Account;
import com.grilo.corebanking.account.entity.CheckingAccount;
import com.grilo.corebanking.account.entity.SavingsAccount;
import com.grilo.corebanking.account.enums.AccountType;
import org.springframework.stereotype.Component;

@Component
public class AccountMapper {

    public AccountResponseDTO toDTO(Account account) {
        return new AccountResponseDTO(
                account.getCustomer().getId(),
                account.getAccountNumber(),
                account.getBranch(),
                account.getBalance(),
                getAccountType(account)
        );
    }

    private AccountType getAccountType(Account account) {
        if (account instanceof CheckingAccount) {
            return AccountType.CHECKING;
        }

        if (account instanceof SavingsAccount) {
            return AccountType.SAVINGS;
        }

        throw new IllegalArgumentException(
                "Unsupported account type: " + account.getClass().getName()
        );
    }
}
