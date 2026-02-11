package com.tigerbank.repository;

import com.tigerbank.domain.BankAccount;

import java.util.Collection;
import java.util.Optional;

public interface BankAccountRepository {
    BankAccount save(BankAccount account);
    Optional<BankAccount> findById(String id);
    Collection<BankAccount> findAll();
    void deleteById(String id);
    void clear();
}
