package com.tigerbank.app;

import com.tigerbank.domain.*;
import com.tigerbank.service.*;

import com.google.inject.Inject;
import java.io.File;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class ConsoleApp {

    private final AccountService accountService;
    private final CategoryService categoryService;
    private final OperationService operationService;
    private final AnalyticsService analyticsService;
    private final ImportExportService importExportService;
    private final BalanceRecalculator balanceRecalculator;

    private final Scanner sc = new Scanner(System.in);

    @Inject
    public ConsoleApp(AccountService accountService,
                      CategoryService categoryService,
                      OperationService operationService,
                      AnalyticsService analyticsService,
                      ImportExportService importExportService,
                      BalanceRecalculator balanceRecalculator) {

        this.accountService = accountService;
        this.categoryService = categoryService;
        this.operationService = operationService;
        this.analyticsService = analyticsService;
        this.importExportService = importExportService;
        this.balanceRecalculator = balanceRecalculator;
    }

    public void run() {
        System.out.println("=== TigerBank Finance App ===");

        while (true) {
            printMenu();
            String cmd = sc.nextLine();

            try {
                switch (cmd) {
                    case "1" -> listAccounts();
                    case "2" -> createAccount();
                    case "3" -> listCategories();
                    case "4" -> createCategory();
                    case "5" -> createOperation();
                    case "6" -> listOperations();
                    case "7" -> analytics();
                    case "8" -> exportMenu();
                    case "9" -> importMenu();
                    case "10" -> recalcBalances();
                    case "0" -> {
                        System.out.println("Bye!");
                        return;
                    }
                    default -> System.out.println("Unknown command");
                }
            } catch (Exception e) {
                System.out.println("ERROR: " + e.getMessage());
                e.printStackTrace();
            }
        }
    }

    private void printMenu() {
        System.out.println("""
                
                1 - List accounts
                2 - Create account
                3 - List categories
                4 - Create category
                5 - Create operation
                6 - List operations
                7 - Analytics
                8 - Export data
                9 - Import data
                10 - Recalculate balances
                0 - Exit
                """);
        System.out.print("Choose: ");
    }

    private void listAccounts() {
        accountService.list().forEach(System.out::println);
    }

    private void createAccount() {
        System.out.print("Name: ");
        String name = sc.nextLine();
        System.out.print("Initial balance: ");
        double bal = Double.parseDouble(sc.nextLine());

        System.out.println(accountService.createAccount(name, bal));
    }

    private void listCategories() {
        categoryService.list().forEach(System.out::println);
    }

    private void createCategory() {
        System.out.print("Type (INCOME/EXPENSE): ");
        CategoryType type = CategoryType.valueOf(sc.nextLine().toUpperCase());
        System.out.print("Name: ");
        String name = sc.nextLine();

        System.out.println(categoryService.create(type, name));
    }

    private void createOperation() {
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

        System.out.println(operationService.create(type, accId, amount, date, catId, desc));
    }

    private void listOperations() {
        operationService.listAll().forEach(System.out::println);
    }

    private void analytics() {
        System.out.print("From date (yyyy-MM-dd): ");
        LocalDate from = LocalDate.parse(sc.nextLine());

        System.out.print("To date (yyyy-MM-dd): ");
        LocalDate to = LocalDate.parse(sc.nextLine());

        double diff = analyticsService.incomeMinusExpense(from, to);
        System.out.println("Income - Expense = " + diff);

        analyticsService.groupByCategory(from, to)
                .forEach((k, v) -> System.out.println(k + " -> " + v));
    }

    private void exportMenu() {
        ImportExportService.ExportFormat format = chooseFormat();

        System.out.print("Enter file name (without extension): ");
        String filename = sc.nextLine();

        try {
            importExportService.exportData(filename, format);
        } catch (Exception e) {
            System.out.println("Export failed: " + e.getMessage());
            e.printStackTrace();
        }
    }




    private void importMenu() {
        ImportExportService.ExportFormat format = chooseFormat();

        System.out.print("Enter file name (without extension): ");
        String filename = sc.nextLine();

        try {
            importExportService.importData(filename, format);
        } catch (Exception e) {
            System.out.println("Import failed: " + e.getMessage());
            e.printStackTrace();
        }
    }



    private ImportExportService.ExportFormat chooseFormat() {
        System.out.println("""
                Choose format:
                1 - JSON
                2 - YAML
                3 - CSV
                """);
        String c = sc.nextLine();

        return switch (c) {
            case "1" -> ImportExportService.ExportFormat.JSON;
            case "2" -> ImportExportService.ExportFormat.YAML;
            case "3" -> ImportExportService.ExportFormat.CSV;
            default -> throw new IllegalArgumentException("Wrong format");
        };
    }

    private void recalcBalances() {
        balanceRecalculator.fullRecalculate();
        System.out.println("Balances recalculated.");
    }
}
