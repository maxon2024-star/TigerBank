package com.tigerbank.factory;

import com.tigerbank.domain.BankAccount;
import java.util.UUID;

public class BankAccountFactory {
    public BankAccount create(String name, double initialBalance) {
        // Устанавливаем initialBalance и текущий balance одинаковыми
        return new BankAccount(UUID.randomUUID().toString(), name, initialBalance, initialBalance);
    }
}