package com.sovereignrat.bank;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/bank")
public class BankController {

    private final BankAccount account = new BankAccount();

    @GetMapping("/balance")
    public double getBalance() {
        return account.getBalance();
    }
    @PostMapping("/deposit/{amount}")
    public String deposit(@PathVariable double amount) {
        account.deposit(amount);
        return "Deposited " + amount + ". New balance: " + account.getBalance();
    }

    @PostMapping("/withdraw/{amount}")
    public String withdraw(@PathVariable double amount) {
        boolean success = account.withdraw(amount);
        if (!success) return "Insufficient funds.";
        return "Withdrew " + amount + ". New balance: " + account.getBalance();
    }
}
