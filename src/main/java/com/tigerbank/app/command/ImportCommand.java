package com.tigerbank.app.command;

import com.tigerbank.service.io.*;
import com.tigerbank.service.TimerService;
import com.google.inject.Inject;
import java.io.File;
import java.util.Scanner;

public class ImportCommand implements Command {
    private final Scanner sc;
    private final JsonImporter jsonImporter;
    private final YamlImporter yamlImporter;
    private final CsvImporter csvImporter;
    private final TimerService timer;

    @Inject
    public ImportCommand(Scanner sc, JsonImporter jsonImporter, YamlImporter yamlImporter, CsvImporter csvImporter, TimerService timer) {
        this.sc = sc;
        this.jsonImporter = jsonImporter;
        this.yamlImporter = yamlImporter;
        this.csvImporter = csvImporter;
        this.timer = timer;
    }

    @Override
    public void execute() throws Exception {
        System.out.println("Choose import format:\n1 - JSON\n2 - YAML\n3 - CSV");
        String format = sc.nextLine();
        System.out.print("filename only: ");
        String filename = sc.nextLine();

        String ext = switch (format) {
            case "1" -> ".json";
            case "2" -> ".yaml";
            case "3" -> ".csv";
            default -> throw new IllegalArgumentException("Неверный формат");
        };

        File file = new File(System.getProperty("user.dir") + "/backups/" + filename + ext);
        if (!file.exists()) throw new Exception("Файл не найден: " + file.getAbsolutePath());

        timer.start();
        switch (format) {
            case "1" -> jsonImporter.importData(file);
            case "2" -> yamlImporter.importData(file);
            case "3" -> csvImporter.importData(file);
        }
        System.out.println("Время выполнения импорта: " + timer.stop().toMillis() + " ms");
    }

    @Override
    public String getDescription() { return "Import data"; }
}