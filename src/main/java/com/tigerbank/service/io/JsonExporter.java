package com.tigerbank.service.io;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.tigerbank.service.facade.*;
import com.google.inject.Inject;
import com.google.inject.name.Named;
import java.io.File;

public class JsonExporter extends AbstractDataExporter {
    private final ObjectMapper jsonMapper;

    @Inject
    public JsonExporter(BankAccountFacade accountFacade, CategoryFacade categoryFacade,
                        OperationFacade operationFacade, @Named("jsonMapper") ObjectMapper jsonMapper) {
        super(accountFacade, categoryFacade, operationFacade);
        this.jsonMapper = jsonMapper;
    }

    @Override
    protected void writeFile(File file, ExportData data) throws Exception {
        jsonMapper.writerWithDefaultPrettyPrinter().writeValue(file, data);
    }
}