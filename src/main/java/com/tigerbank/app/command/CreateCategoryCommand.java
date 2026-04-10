package com.tigerbank.app.command;

import com.tigerbank.domain.CategoryType;
import com.tigerbank.service.facade.CategoryFacade;
import com.google.inject.Inject;
import java.util.Scanner;

public class CreateCategoryCommand implements Command {
    private final CategoryFacade facade;
    private final Scanner sc;

    @Inject
    public CreateCategoryCommand(CategoryFacade facade, Scanner sc) {
        this.facade = facade;
        this.sc = sc;
    }

    @Override
    public void execute() {
        System.out.print("Type (INCOME/EXPENSE): ");
        CategoryType type = CategoryType.valueOf(sc.nextLine().toUpperCase());
        System.out.print("Name: ");
        String name = sc.nextLine();
        System.out.println(facade.createCategory(type, name));
    }

    @Override
    public String getDescription() { return "Create category"; }
}