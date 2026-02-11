package com.tigerbank.repository;

import com.tigerbank.domain.Operation;

import java.time.LocalDate;
import java.util.Collection;
import java.util.Optional;

public interface OperationRepository {
    Operation save(Operation op);
    Optional<Operation> findById(String id);
    Collection<Operation> findAll();
    Collection<Operation> findByPeriod(LocalDate from, LocalDate to);
    void deleteById(String id);
    void clear();
}
