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

    public void fullRecalculate() {
        // 1. Откатываем счета к их НАЧАЛЬНОМУ балансу (а не к 0.0)
        for (BankAccount a : accounts.findAll()) {
            a.setBalance(a.getInitialBalance());
            accounts.save(a);
        }

        // 2. Накатываем все операции заново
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