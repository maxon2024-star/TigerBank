package com.tigerbank.factory;

import com.tigerbank.domain.Operation;
import com.tigerbank.domain.OperationType;
import java.time.LocalDate;
import java.util.UUID;

public class OperationFactory {
    public Operation create(OperationType type, String bankAccountId, double amount,
                            LocalDate date, String categoryId, String description) {
        return new Operation(UUID.randomUUID().toString(), type, bankAccountId, amount, date, categoryId, description);
    }
}