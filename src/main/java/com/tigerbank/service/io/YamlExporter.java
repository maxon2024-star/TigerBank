package com.tigerbank.service.io;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.tigerbank.service.facade.*;
import com.google.inject.Inject;
import com.google.inject.name.Named;
import java.io.File;

public class YamlExporter extends AbstractDataExporter {
    private final ObjectMapper yamlMapper;

    @Inject
    public YamlExporter(BankAccountFacade accountFacade, CategoryFacade categoryFacade,
                        OperationFacade operationFacade, @Named("yamlMapper") ObjectMapper yamlMapper) {
        super(accountFacade, categoryFacade, operationFacade);
        this.yamlMapper = yamlMapper;
    }

    @Override
    protected void writeFile(File file, ExportData data) throws Exception {
        yamlMapper.writeValue(file, data);
    }
}