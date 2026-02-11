package com.tigerbank.service;

import com.tigerbank.domain.Operation;
import com.tigerbank.domain.OperationType;
import com.google.inject.Inject;

import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

public class AnalyticsService {
    private final OperationService opService;

    @Inject
    public AnalyticsService(OperationService opService) {
        this.opService = opService;
    }

    // разница доходов и расходов за период
    public double incomeMinusExpense(LocalDate from, LocalDate to) {
        Collection<Operation> ops = opService.listByPeriod(from, to);
        double income = ops.stream().filter(o -> o.getType() == OperationType.INCOME).mapToDouble(Operation::getAmount).sum();
        double expense = ops.stream().filter(o -> o.getType() == OperationType.EXPENSE).mapToDouble(Operation::getAmount).sum();
        return income - expense;
    }

    // группировка по категории id -> сумма
    public Map<String, Double> groupByCategory(LocalDate from, LocalDate to) {
        Collection<Operation> ops = opService.listByPeriod(from, to);
        return ops.stream().collect(Collectors.groupingBy(Operation::getCategoryId, Collectors.summingDouble(Operation::getAmount)));
    }
}
