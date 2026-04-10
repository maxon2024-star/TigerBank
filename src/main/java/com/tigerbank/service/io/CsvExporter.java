package com.tigerbank.service.io;

import com.tigerbank.domain.Operation;
import com.tigerbank.service.facade.*;
import com.google.inject.Inject;
import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVPrinter;
import java.io.File;
import java.io.FileWriter;

public class CsvExporter extends AbstractDataExporter {

    @Inject
    public CsvExporter(BankAccountFacade accountFacade, CategoryFacade categoryFacade, OperationFacade operationFacade) {
        super(accountFacade, categoryFacade, operationFacade);
    }

    @Override
    protected void writeFile(File file, ExportData data) throws Exception {
        try (CSVPrinter printer = new CSVPrinter(new FileWriter(file), CSVFormat.DEFAULT.withHeader("id", "type", "accountId", "amount", "date", "categoryId", "description"))) {
            for (Operation op : data.operations) {
                printer.printRecord(
                        op.getId(), op.getType().name(), op.getBankAccountId(),
                        op.getAmount(), op.getDate().toString(), op.getCategoryId(), op.getDescription()
                );
            }
        }
    }
}