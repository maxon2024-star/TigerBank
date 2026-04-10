package com.tigerbank.app.command;

import com.tigerbank.service.facade.AnalyticsFacade;
import com.google.inject.Inject;
import java.time.LocalDate;
import java.util.Scanner;

public class AnalyticsCommand implements Command {
    private final AnalyticsFacade facade;
    private final Scanner sc;

    @Inject
    public AnalyticsCommand(AnalyticsFacade facade, Scanner sc) {
        this.facade = facade;
        this.sc = sc;
    }

    @Override
    public void execute() {
        System.out.print("From date (yyyy-MM-dd): ");
        LocalDate from = LocalDate.parse(sc.nextLine());
        System.out.print("To date (yyyy-MM-dd): ");
        LocalDate to = LocalDate.parse(sc.nextLine());

        System.out.println("Income - Expense = " + facade.incomeMinusExpense(from, to));
        System.out.println("--- По категориям ---");
        facade.groupByCategory(from, to).forEach((k, v) -> System.out.println(k + " -> " + v));
    }

    @Override
    public String getDescription() { return "Analytics"; }
}