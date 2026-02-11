package com.tigerbank.service;

import com.tigerbank.domain.BankAccount;
import com.tigerbank.domain.Operation;
import com.tigerbank.domain.OperationType;
import com.tigerbank.repository.BankAccountRepository;
import com.tigerbank.repository.OperationRepository;
import com.google.inject.Inject;

import java.time.LocalDate;
import java.util.Collection;
import java.util.Optional;

public class OperationService {
    private final OperationRepository opRepo;
    private final BankAccountRepository accountRepo;

    @Inject
    public OperationService(OperationRepository opRepo, BankAccountRepository accountRepo) {
        this.opRepo = opRepo;
        this.accountRepo = accountRepo;
    }

    public Operation create(OperationType type, String accountId, double amount, LocalDate date, String categoryId, String desc) {
        Operation op = new Operation(type, accountId, amount, date, categoryId, desc);
        applyToAccountBalance(op);
        return opRepo.save(op);
    }

    private void applyToAccountBalance(Operation op) {
        accountRepo.findById(op.getBankAccountId()).ifPresent(account -> {
            double b = account.getBalance();
            if (op.getType() == OperationType.INCOME) b += op.getAmount();
            else b -= op.getAmount();
            account.setBalance(b);
            accountRepo.save(account);
        });
    }

    public void delete(String id) {
        Optional<Operation> opOpt = opRepo.findById(id);
        if (opOpt.isPresent()) {
            Operation op = opOpt.get();
            // reverse effect on account
            accountRepo.findById(op.getBankAccountId()).ifPresent(account -> {
                double b = account.getBalance();
                if (op.getType() == OperationType.INCOME) b -= op.getAmount();
                else b += op.getAmount();
                account.setBalance(b);
                accountRepo.save(account);
            });
            opRepo.deleteById(id);
        }
    }

    public Collection<Operation> listAll() { return opRepo.findAll(); }

    public Collection<Operation> listByPeriod(LocalDate from, LocalDate to) { return opRepo.findByPeriod(from, to); }
}
