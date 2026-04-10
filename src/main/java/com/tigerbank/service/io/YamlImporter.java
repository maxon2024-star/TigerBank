package com.tigerbank.service.io;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.tigerbank.service.facade.*;
import com.google.inject.Inject;
import com.google.inject.name.Named;
import java.io.File;

public class YamlImporter extends AbstractDataImporter {
    private final ObjectMapper yamlMapper;

    @Inject
    // ДОБАВЛЕНА АННОТАЦИЯ @Named("yamlMapper")
    public YamlImporter(BankAccountFacade accountFacade, CategoryFacade categoryFacade,
                        OperationFacade operationFacade, @Named("yamlMapper") ObjectMapper yamlMapper) {
        super(accountFacade, categoryFacade, operationFacade);
        this.yamlMapper = yamlMapper;
    }

    @Override
    protected ExportData parseFile(File file) throws Exception {
        return yamlMapper.readValue(file, ExportData.class);
    }
}