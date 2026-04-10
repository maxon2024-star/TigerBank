package com.tigerbank.service.io;

import com.tigerbank.domain.Operation;
import com.tigerbank.domain.OperationType;
import com.tigerbank.service.facade.*;
import com.google.inject.Inject;
import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVParser;
import org.apache.commons.csv.CSVRecord;

import java.io.File;
import java.io.FileReader;
import java.time.LocalDate;
import java.util.ArrayList;

public class CsvImporter extends AbstractDataImporter {

    @Inject
    public CsvImporter(BankAccountFacade accountFacade, CategoryFacade categoryFacade, OperationFacade operationFacade) {
        super(accountFacade, categoryFacade, operationFacade);
    }

    @Override
    protected ExportData parseFile(File file) throws Exception {
        ExportData data = new ExportData();
        try (CSVParser parser = new CSVParser(new FileReader(file), CSVFormat.DEFAULT.withFirstRecordAsHeader())) {
            for (CSVRecord r : parser) {
                // В CSV мы экспортируем/импортируем только операции
                Operation op = new Operation(
                        r.get("id"),
                        OperationType.valueOf(r.get("type")),
                        r.get("accountId"),
                        Double.parseDouble(r.get("amount")),
                        LocalDate.parse(r.get("date")),
                        r.get("categoryId"),
                        r.get("description")
                );
                data.operations.add(op);
            }
        }
        return data;
    }
}