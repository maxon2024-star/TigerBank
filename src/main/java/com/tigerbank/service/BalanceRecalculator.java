package com.tigerbank.service;

import com.tigerbank.domain.BankAccount;
import com.tigerbank.domain.Operation;
import com.tigerbank.domain.OperationType;
import com.tigerbank.repository.BankAccountRepository;
import com.tigerbank.repository.OperationRepository;
import com.google.inject.Inject;

import java.util.Collection;

public class BalanceRecalculator {
    private final BankAccountRepository accounts;
    private final OperationRepository operations;

    @Inject
    public BalanceRecalculator(BankAccountRepository accounts, OperationRepository operations) {
        this.accounts = accounts;
        this.operations = operations;
    }

    // полная пересчётка балансов от 0 (все операции применяются заново)
    public void fullRecalculate() {
        // нулием счета
        for (BankAccount a : accounts.findAll()) {
            a.setBalance(0.0);
            accounts.save(a);
        }

        Collection<Operation> ops = operations.findAll();
        for (Operation o : ops) {
            accounts.findById(o.getBankAccountId()).ifPresent(account -> {
                double b = account.getBalance();
                if (o.getType() == OperationType.INCOME) b += o.getAmount();
                else b -= o.getAmount();
                account.setBalance(b);
                accounts.save(account);
            });
        }
    }
}
