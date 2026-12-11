package com.grilo.corebanking.account.service;

import com.grilo.corebanking.account.factory.AccountFactory;
import com.grilo.corebanking.account.dto.AccountRequestDTO;
import com.grilo.corebanking.account.dto.AccountResponseDTO;
import com.grilo.corebanking.account.entity.Account;
import com.grilo.corebanking.account.exceptions.NotFoundException;
import com.grilo.corebanking.account.mapper.AccountMapper;
import com.grilo.corebanking.account.repository.AccountRepository;
import com.grilo.corebanking.customer.entity.Customer;
import com.grilo.corebanking.customer.repository.CustomerRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

@Service
public class AccountService {

    private final AccountRepository accountRepository;
    private final CustomerRepository customerRepository;
    private final AccountMapper accountMapper;
    private final AccountFactory accountFactory;

    public AccountService(
            AccountRepository accountRepository,
            CustomerRepository customerRepository,
            AccountMapper accountMapper,
            AccountFactory accountFactory) {

        this.accountRepository = accountRepository;
        this.customerRepository = customerRepository;
        this.accountMapper = accountMapper;
        this.accountFactory = accountFactory;

    }

    public AccountResponseDTO findByAccountNumber(String accountNumber) {
        Account account = accountRepository.findByAccountNumber(accountNumber)
                .orElseThrow(() -> new NotFoundException("Account not found"));

        return accountMapper.toDTO(account);
    }

    public List<AccountResponseDTO> findByCustomerId(Long customerId) {
        return accountRepository.findAllByCustomer_Id(customerId)
                .stream()
                .map(accountMapper::toDTO)
                .toList();
    }

    public AccountResponseDTO save(AccountRequestDTO dto) {
        Customer customer = customerRepository
                .findById(dto.customerId())
                .orElseThrow(() -> new NotFoundException("Customer not found"));

        String accountNumber = generateUniqueAccountNumber();
        String branch = "0001";

        Account account = accountFactory.create(dto.type(), accountNumber, branch, dto.password(), customer);

        Account savedAccount = accountRepository.save(account);

        return accountMapper.toDTO(savedAccount);
    }

    private String generateUniqueAccountNumber() {
        String accountNumber;

        do {
            int number = ThreadLocalRandom.current()
                    .nextInt(100_000, 1_000_000);

            accountNumber = String.valueOf(number);
        } while (accountRepository.existsByAccountNumber(accountNumber));

        return accountNumber;
    }
}
