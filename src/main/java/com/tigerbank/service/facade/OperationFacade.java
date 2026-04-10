package com.tigerbank.service.facade;

import com.tigerbank.domain.*;
import com.tigerbank.factory.OperationFactory;
import com.tigerbank.repository.*;
import com.google.inject.Inject;
import java.time.LocalDate;
import java.util.Collection;

public class OperationFacade {
    private final OperationRepository opRepo;
    private final BankAccountRepository accountRepo;
    private final OperationFactory factory;

    @Inject
    public OperationFacade(OperationRepository opRepo, BankAccountRepository accountRepo, OperationFactory factory) {
        this.opRepo = opRepo;
        this.accountRepo = accountRepo;
        this.factory = factory;
    }

    public Operation createOperation(OperationType type, String accountId, double amount,
                                     LocalDate date, String categoryId, String desc) {
        Operation op = factory.create(type, accountId, amount, date, categoryId, desc);
        // Изменение баланса скрыто за фасадом
        accountRepo.findById(accountId).ifPresent(account -> {
            double b = account.getBalance();
            account.setBalance(type == OperationType.INCOME ? b + amount : b - amount);
            accountRepo.save(account);
        });
        return opRepo.save(op);
    }

    public Collection<Operation> listAll() { return opRepo.findAll(); }
}