package com.tigerbank.app;

import com.tigerbank.app.command.Command;
import com.google.inject.Inject;
import java.util.Map;
import java.util.Scanner;

public class ConsoleApp {

    private final Map<String, Command> commands;
    private final Scanner sc;

    @Inject
    public ConsoleApp(Map<String, Command> commands, Scanner sc) {
        this.commands = commands;
        this.sc = sc;
    }

    public void run() {
        System.out.println("=== TigerBank Finance App (SOLID & GoF Edition) ===");

        while (true) {
            System.out.println("\n-------------------- Меню --------------------");
            commands.forEach((key, cmd) -> System.out.println(key + " - " + cmd.getDescription()));
            System.out.println("0 - Выход");
            System.out.print("Выберите действие: ");

            String cmdKey = sc.nextLine();
            if (cmdKey.equals("0")) {
                System.out.println("Работа завершена. До свидания!");
                return;
            }

            Command command = commands.get(cmdKey);
            if (command != null) {
                try {
                    command.execute();
                } catch (Exception e) {
                    System.out.println("[ОШИБКА] Не удалось выполнить операцию: " + e.getMessage());
                }
            } else {
                System.out.println("Неизвестная команда. Попробуйте еще раз.");
            }
        }
    }
}