package net.youssef.accountservice;

import net.youssef.accountservice.client.CustomerRestClient;
import net.youssef.accountservice.entities.BankAccount;
import net.youssef.accountservice.enums.AccountType;
import net.youssef.accountservice.repository.BankAccountRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Bean;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@SpringBootApplication
@EnableFeignClients
public class AccountServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(AccountServiceApplication.class, args);
    }

    @Bean
    CommandLineRunner commandLineRunner(BankAccountRepository bankAccountRepository, CustomerRestClient customerRestClient) {
        return args -> {
            customerRestClient.allCustomers().forEach(c -> {
                List<BankAccount> bankAccounts = List.of(
                        BankAccount.builder().accountId(UUID.randomUUID().toString())
                                .currency("MAD")
                                .balance(Math.random() * 1000)
                                .createdAt(LocalDate.now())
                                .type(AccountType.CURRENT_ACCOUNT)
                                .customerId(c.getId())
                                .build(),

                        BankAccount.builder().accountId(UUID.randomUUID().toString())
                                .currency("MAD")
                                .balance(Math.random() * 2000)
                                .createdAt(LocalDate.now())
                                .type(AccountType.SAVING_ACCOUNT)
                                .customerId(c.getId())
                                .build()
                );

                bankAccountRepository.saveAll(bankAccounts);
            });

        };
    }
}
