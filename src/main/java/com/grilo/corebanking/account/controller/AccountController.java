
package com.grilo.corebanking.account.controller;

import com.grilo.corebanking.account.dto.AccountRequestDTO;
import com.grilo.corebanking.account.dto.AccountResponseDTO;
import com.grilo.corebanking.account.service.AccountService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/accounts")
public class AccountController {

    private final AccountService accountService;

    public AccountController(AccountService accountService) {
        this.accountService = accountService;
    }

    @GetMapping("/number/{number}")
    public AccountResponseDTO findByNumber(@PathVariable String number) {
        return accountService.findByAccountNumber(number);
    }

    @GetMapping("/customer/{customerId}")
    public List<AccountResponseDTO> findByCustomerId(@PathVariable Long customerId) {
        return accountService.findByCustomerId(customerId);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public AccountResponseDTO save(@Valid @RequestBody AccountRequestDTO dto) {
        return accountService.save(dto);
    }
}