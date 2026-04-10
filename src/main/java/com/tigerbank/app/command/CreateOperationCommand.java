package com.tigerbank.app.command;

import com.tigerbank.domain.OperationType;
import com.tigerbank.service.facade.OperationFacade;
import com.google.inject.Inject;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class CreateOperationCommand implements Command {
    private final OperationFacade facade;
    private final Scanner sc;

    @Inject
    public CreateOperationCommand(OperationFacade facade, Scanner sc) {
        this.facade = facade;
        this.sc = sc;
    }

    @Override
    public void execute() {
        System.out.print("Type (INCOME/EXPENSE): ");
        OperationType type = OperationType.valueOf(sc.nextLine().toUpperCase());
        System.out.print("Account ID: ");
        String accId = sc.nextLine();
        System.out.print("Amount: ");
        double amount = Double.parseDouble(sc.nextLine());
        System.out.print("Date (yyyy-MM-dd): ");
        LocalDate date = LocalDate.parse(sc.nextLine(), DateTimeFormatter.ISO_LOCAL_DATE);
        System.out.print("Category ID: ");
        String catId = sc.nextLine();
        System.out.print("Description: ");
        String desc = sc.nextLine();

        System.out.println(facade.createOperation(type, accId, amount, date, catId, desc));
    }

    @Override
    public String getDescription() { return "Create operation"; }
}