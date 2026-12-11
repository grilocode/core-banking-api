package com.grilo.corebanking.account.entity;

import com.grilo.corebanking.account.enums.AccountStatus;
import com.grilo.corebanking.customer.entity.Customer;
import jakarta.persistence.*;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.math.BigDecimal;
import java.util.UUID;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "account_type")
public abstract class Account {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Size(min = 5, max = 12)
    @Column(nullable = false, unique = true)
    private String accountNumber;

    @Size(min = 4, max = 4)
    @Column(nullable = false)
    private String branch;

    @Column(nullable = false)
    @PositiveOrZero
    private BigDecimal balance;

    @Size(min = 6, max = 6)
    @Column(nullable = false)
    private String password;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private AccountStatus accountStatus;

    @ManyToOne
    @JoinColumn(name = "customer_id", nullable = false)
    private Customer customer;

    protected Account(
            String accountNumber,
            String branch,
            String password,
            Customer customer
    ) {
        this.accountNumber = accountNumber;
        this.branch = branch;
        this.balance = BigDecimal.ZERO;
        this.password = password;
        this.accountStatus = AccountStatus.ACTIVE;
        this.customer = customer;
    }
}
