package com.tigerbank.app.command;

import com.tigerbank.service.facade.BankAccountFacade;
import com.google.inject.Inject;
import java.util.Scanner;

public class CreateAccountCommand implements Command {
    private final BankAccountFacade facade;
    private final Scanner sc;

    @Inject
    public CreateAccountCommand(BankAccountFacade facade, Scanner sc) {
        this.facade = facade;
        this.sc = sc;
    }

    @Override
    public void execute() {
        System.out.print("Name: ");
        String name = sc.nextLine();
        System.out.print("Initial balance: ");
        double bal = Double.parseDouble(sc.nextLine());
        System.out.println(facade.createAccount(name, bal));
    }

    @Override
    public String getDescription() { return "Create account"; }
}