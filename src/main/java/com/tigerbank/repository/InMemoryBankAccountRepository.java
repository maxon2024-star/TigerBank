package com.tigerbank.repository;

import com.tigerbank.domain.BankAccount;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

public class InMemoryBankAccountRepository implements BankAccountRepository {
    private final Map<String, BankAccount> map = new ConcurrentHashMap<>();

    @Override
    public BankAccount save(BankAccount account) {
        map.put(account.getId(), account);
        return account;
    }

    @Override
    public Optional<BankAccount> findById(String id) { return Optional.ofNullable(map.get(id)); }

    @Override
    public Collection<BankAccount> findAll() { return Collections.unmodifiableCollection(map.values()); }

    @Override
    public void deleteById(String id) { map.remove(id); }

    @Override
    public void clear() { map.clear(); }
}
