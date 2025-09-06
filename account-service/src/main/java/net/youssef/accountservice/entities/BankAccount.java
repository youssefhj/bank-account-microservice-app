package net.youssef.accountservice.entities;

import jakarta.persistence.*;
import lombok.*;
import net.youssef.accountservice.Model.Customer;
import net.youssef.accountservice.enums.AccountType;

import java.time.LocalDate;

@Entity
@NoArgsConstructor @AllArgsConstructor @Getter @Setter @ToString @Builder
public class BankAccount {
    @Id
    private String accountId;

    private double balance;

    private LocalDate createdAt;

    private String currency;

    @Enumerated(EnumType.STRING)
    private AccountType type;

    @Transient
    private Customer customer;

    private Long customerId;
}
