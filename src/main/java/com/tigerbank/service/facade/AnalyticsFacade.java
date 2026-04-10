package com.tigerbank.service.facade;

import com.tigerbank.domain.Operation;
import com.tigerbank.domain.OperationType;
import com.tigerbank.repository.OperationRepository;
import com.google.inject.Inject;

import java.time.LocalDate;
import java.util.Collection;
import java.util.Map;
import java.util.stream.Collectors;

public class AnalyticsFacade {
    private final OperationRepository opRepo;

    @Inject
    public AnalyticsFacade(OperationRepository opRepo) {
        this.opRepo = opRepo;
    }

    public double incomeMinusExpense(LocalDate from, LocalDate to) {
        Collection<Operation> ops = opRepo.findByPeriod(from, to);
        double income = ops.stream().filter(o -> o.getType() == OperationType.INCOME).mapToDouble(Operation::getAmount).sum();
        double expense = ops.stream().filter(o -> o.getType() == OperationType.EXPENSE).mapToDouble(Operation::getAmount).sum();
        return income - expense;
    }

    public Map<String, Double> groupByCategory(LocalDate from, LocalDate to) {
        Collection<Operation> ops = opRepo.findByPeriod(from, to);
        return ops.stream().collect(Collectors.groupingBy(Operation::getCategoryId, Collectors.summingDouble(Operation::getAmount)));
    }
}