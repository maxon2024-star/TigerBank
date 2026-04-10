package com.tigerbank.service.facade;

import com.tigerbank.domain.BankAccount;
import com.tigerbank.factory.BankAccountFactory;
import com.tigerbank.repository.BankAccountRepository;
import com.google.inject.Inject;
import java.util.Collection;

public class BankAccountFacade {
    private final BankAccountRepository repo;
    private final BankAccountFactory factory;

    @Inject
    public BankAccountFacade(BankAccountRepository repo, BankAccountFactory factory) {
        this.repo = repo;
        this.factory = factory;
    }

    public BankAccount createAccount(String name, double initialBalance) {
        BankAccount account = factory.create(name, initialBalance);
        return repo.save(account);
    }

    public Collection<BankAccount> list() { return repo.findAll(); }
    public void delete(String id) { repo.deleteById(id); }
}