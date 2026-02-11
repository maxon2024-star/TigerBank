package com.tigerbank.service;

import com.fasterxml.jackson.databind.*;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.fasterxml.jackson.dataformat.yaml.YAMLFactory;
import com.google.inject.Inject;
import com.tigerbank.domain.*;

import org.apache.commons.csv.*;

import java.io.*;
import java.time.LocalDate;
import java.util.*;

public class ImportExportService {

    public enum ExportFormat {
        JSON, YAML, CSV
    }

    private final AccountService accountService;
    private final CategoryService categoryService;
    private final OperationService operationService;

    private final ObjectMapper jsonMapper;
    private final ObjectMapper yamlMapper;

    @Inject
    public ImportExportService(AccountService accountService,
                               CategoryService categoryService,
                               OperationService operationService) {

        this.accountService = accountService;
        this.categoryService = categoryService;
        this.operationService = operationService;

        jsonMapper = new ObjectMapper();
        yamlMapper = new ObjectMapper(new YAMLFactory());

        jsonMapper.registerModule(new JavaTimeModule());
        yamlMapper.registerModule(new JavaTimeModule());

        jsonMapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
        yamlMapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);

        jsonMapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
        yamlMapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
    }

    // ================= PUBLIC API =================

    public void exportData(String filename, ExportFormat format) throws Exception {
        File file = resolveFile(filename, format);

        switch (format) {
            case JSON -> exportJson(file);
            case YAML -> exportYaml(file);
            case CSV -> exportCsv(file);
        }

        System.out.println("Exported to: " + file.getAbsolutePath());
    }

    public void importData(String filename, ExportFormat format) throws Exception {
        File file = resolveFile(filename, format);

        switch (format) {
            case JSON -> importJson(file);
            case YAML -> importYaml(file);
            case CSV -> importCsv(file);
        }

        System.out.println("Imported from: " + file.getAbsolutePath());
    }

    // ================= EXPORT =================

    private void exportJson(File file) throws Exception {
        ExportData data = collectData();
        jsonMapper.writerWithDefaultPrettyPrinter().writeValue(file, data);
    }

    private void exportYaml(File file) throws Exception {
        ExportData data = collectData();
        yamlMapper.writeValue(file, data);
    }

    private void exportCsv(File file) throws Exception {
        List<Operation> operations = new ArrayList<>(operationService.listAll());

        try (CSVPrinter printer = new CSVPrinter(
                new FileWriter(file),
                CSVFormat.DEFAULT.withHeader(
                        "id", "type", "accountId", "amount", "date", "categoryId", "description"
                )
        )) {
            for (Operation op : operations) {
                printer.printRecord(
                        op.getId(),
                        op.getType().name(),
                        op.getBankAccountId(),
                        op.getAmount(),
                        op.getDate().toString(),
                        op.getCategoryId(),
                        op.getDescription()
                );
            }
        }
    }

    // ================= IMPORT =================

    private void importJson(File file) throws Exception {
        ExportData data = jsonMapper.readValue(file, ExportData.class);
        restoreData(data);
    }

    private void importYaml(File file) throws Exception {
        ExportData data = yamlMapper.readValue(file, ExportData.class);
        restoreData(data);
    }

    private void importCsv(File file) throws Exception {
        try (CSVParser parser = new CSVParser(
                new FileReader(file),
                CSVFormat.DEFAULT.withFirstRecordAsHeader()
        )) {
            for (CSVRecord r : parser) {
                operationService.create(
                        OperationType.valueOf(r.get("type")),
                        r.get("accountId"),
                        Double.parseDouble(r.get("amount")),
                        LocalDate.parse(r.get("date")),
                        r.get("categoryId"),
                        r.get("description")
                );
            }
        }
    }

    // ================= HELPERS =================

    private ExportData collectData() {
        return new ExportData(
                new ArrayList<>(accountService.list()),
                new ArrayList<>(categoryService.list()),
                new ArrayList<>(operationService.listAll())
        );
    }

    private void restoreData(ExportData data) {

        // ===== Accounts =====
        for (BankAccount acc : data.accounts) {
            boolean exists = accountService.list().stream()
                    .anyMatch(a -> a.getName().equalsIgnoreCase(acc.getName()));

            if (!exists) {
                accountService.createAccount(acc.getName(), acc.getBalance());
            } else {
                System.out.println("Skip account (already exists): " + acc.getName());
            }
        }

        // ===== Categories =====
        for (Category cat : data.categories) {
            boolean exists = categoryService.list().stream()
                    .anyMatch(c ->
                            c.getName().equalsIgnoreCase(cat.getName()) &&
                                    c.getType() == cat.getType()
                    );

            if (!exists) {
                categoryService.create(cat.getType(), cat.getName());
            } else {
                System.out.println("Skip category (already exists): " + cat.getName());
            }
        }

        // ===== Operations =====
        for (Operation op : data.operations) {
            boolean exists = operationService.listAll().stream()
                    .anyMatch(o ->
                            o.getBankAccountId().equals(op.getBankAccountId()) &&
                                    o.getDate().equals(op.getDate()) &&
                                    o.getAmount() == op.getAmount() &&
                                    Objects.equals(o.getDescription(), op.getDescription())
                    );

            if (!exists) {
                operationService.create(
                        op.getType(),
                        op.getBankAccountId(),
                        op.getAmount(),
                        op.getDate(),
                        op.getCategoryId(),
                        op.getDescription()
                );
            } else {
                System.out.println("Skip operation (already exists): " + op.getDescription());
            }
        }

        System.out.println("Import finished with duplicate check.");
    }


    private File resolveFile(String filename, ExportFormat format) {
        File root = new File(System.getProperty("user.dir"));
        File backupsDir = new File(root, "backups");

        if (!backupsDir.exists()) {
            backupsDir.mkdirs();
        }

        String ext = switch (format) {
            case JSON -> ".json";
            case YAML -> ".yaml";
            case CSV -> ".csv";
        };

        return new File(backupsDir, filename + ext);
    }

    // ================= DTO =================

    public static class ExportData {
        public List<BankAccount> accounts;
        public List<Category> categories;
        public List<Operation> operations;

        public ExportData() {}

        public ExportData(List<BankAccount> accounts,
                          List<Category> categories,
                          List<Operation> operations) {
            this.accounts = accounts;
            this.categories = categories;
            this.operations = operations;
        }
    }
}
