package com.tigerbank.app.command;

import com.tigerbank.service.facade.BankAccountFacade;
import com.google.inject.Inject;

public class ListAccountsCommand implements Command {
    private final BankAccountFacade facade;

    @Inject
    public ListAccountsCommand(BankAccountFacade facade) { this.facade = facade; }

    @Override
    public void execute() {
        facade.list().forEach(System.out::println);
    }

    @Override
    public String getDescription() { return "List accounts"; }
}