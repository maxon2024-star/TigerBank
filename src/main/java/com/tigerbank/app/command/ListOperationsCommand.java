package com.tigerbank.app.command;

import com.tigerbank.service.facade.OperationFacade;
import com.google.inject.Inject;

public class ListOperationsCommand implements Command {
    private final OperationFacade facade;

    @Inject
    public ListOperationsCommand(OperationFacade facade) { this.facade = facade; }

    @Override
    public void execute() {
        facade.listAll().forEach(System.out::println);
    }

    @Override
    public String getDescription() { return "List operations"; }
}