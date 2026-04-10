package com.tigerbank.app.command;

import com.tigerbank.service.facade.CategoryFacade;
import com.google.inject.Inject;

public class ListCategoriesCommand implements Command {
    private final CategoryFacade facade;

    @Inject
    public ListCategoriesCommand(CategoryFacade facade) { this.facade = facade; }

    @Override
    public void execute() {
        facade.list().forEach(System.out::println);
    }

    @Override
    public String getDescription() { return "List categories"; }
}