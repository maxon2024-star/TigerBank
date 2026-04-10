package com.tigerbank.service.io;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.tigerbank.service.facade.*;
import com.google.inject.Inject;
import com.google.inject.name.Named;
import java.io.File;

public class JsonImporter extends AbstractDataImporter {
    private final ObjectMapper jsonMapper;

    @Inject
    // ДОБАВЛЕНА АННОТАЦИЯ @Named("jsonMapper")
    public JsonImporter(BankAccountFacade accountFacade, CategoryFacade categoryFacade,
                        OperationFacade operationFacade, @Named("jsonMapper") ObjectMapper jsonMapper) {
        super(accountFacade, categoryFacade, operationFacade);
        this.jsonMapper = jsonMapper;
    }

    @Override
    protected ExportData parseFile(File file) throws Exception {
        return jsonMapper.readValue(file, ExportData.class);
    }
}