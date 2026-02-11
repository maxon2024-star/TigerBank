package com.tigerbank.service;

import com.tigerbank.domain.BankAccount;
import com.tigerbank.repository.BankAccountRepository;
import com.google.inject.Inject;

import java.util.Collection;
import java.util.Optional;

public class AccountService {
    private final BankAccountRepository repo;

    @Inject
    public AccountService(BankAccountRepository repo) {
        this.repo = repo;
    }

    public BankAccount createAccount(String name, double initialBalance) {
        BankAccount account = new BankAccount(name, initialBalance);
        return repo.save(account);
    }

    public Optional<BankAccount> getById(String id) { return repo.findById(id); }

    public Collection<BankAccount> list() { return repo.findAll(); }

    public void updateName(String id, String newName) {
        repo.findById(id).ifPresent(a -> { a.setName(newName); repo.save(a); });
    }

    public void setBalance(String id, double newBalance) {
        repo.findById(id).ifPresent(a -> { a.setBalance(newBalance); repo.save(a); });
    }

    public void delete(String id) { repo.deleteById(id); }
}
