package com.tigerbank.app.command;

import com.tigerbank.service.io.*;
import com.tigerbank.service.TimerService;
import com.google.inject.Inject;
import java.io.File;
import java.util.Scanner;

public class ExportCommand implements Command {
    private final Scanner sc;
    private final JsonExporter jsonExporter;
    private final YamlExporter yamlExporter;
    private final CsvExporter csvExporter;
    private final TimerService timer;

    @Inject
    public ExportCommand(Scanner sc, JsonExporter jsonExporter, YamlExporter yamlExporter, CsvExporter csvExporter, TimerService timer) {
        this.sc = sc;
        this.jsonExporter = jsonExporter;
        this.yamlExporter = yamlExporter;
        this.csvExporter = csvExporter;
        this.timer = timer;
    }

    @Override
    public void execute() throws Exception {
        System.out.println("Choose export format:\n1 - JSON\n2 - YAML\n3 - CSV");
        String format = sc.nextLine();
        System.out.print("Type filename only: ");
        String filename = sc.nextLine();

        String ext = switch (format) {
            case "1" -> ".json";
            case "2" -> ".yaml";
            case "3" -> ".csv";
            default -> throw new IllegalArgumentException("Неверный формат");
        };

        File file = new File(System.getProperty("user.dir") + "/backups/" + filename + ext);

        timer.start();
        switch (format) {
            case "1" -> jsonExporter.exportData(file);
            case "2" -> yamlExporter.exportData(file);
            case "3" -> csvExporter.exportData(file);
        }
        System.out.println("Время выполнения экспорта: " + timer.stop().toMillis() + " ms");
    }

    @Override
    public String getDescription() { return "Export data"; }
}