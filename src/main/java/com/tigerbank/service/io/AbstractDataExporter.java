package com.tigerbank.service.io;

import com.tigerbank.domain.BankAccount;
import com.tigerbank.domain.Category;
import com.tigerbank.domain.Operation;
import com.tigerbank.service.facade.BankAccountFacade;
import com.tigerbank.service.facade.CategoryFacade;
import com.tigerbank.service.facade.OperationFacade;

import java.io.File;
import java.util.ArrayList;

public abstract class AbstractDataExporter {
    protected final BankAccountFacade accountFacade;
    protected final CategoryFacade categoryFacade;
    protected final OperationFacade operationFacade;

    public AbstractDataExporter(BankAccountFacade accountFacade, CategoryFacade categoryFacade, OperationFacade operationFacade) {
        this.accountFacade = accountFacade;
        this.categoryFacade = categoryFacade;
        this.operationFacade = operationFacade;
    }

    // Шаблонный метод
    public final void exportData(File file) throws Exception {
        System.out.println("Сбор данных для экспорта...");
        ExportData data = collectData();

        File parent = file.getParentFile();
        if (parent != null && !parent.exists()) {
            parent.mkdirs(); // Создаем папку backups, если её нет
        }

        writeFile(file, data); // Абстрактный шаг записи
        System.out.println("Экспорт успешно завершен в файл: " + file.getAbsolutePath());
    }

    private ExportData collectData() {
        return new ExportData(
                new ArrayList<>(accountFacade.list()),
                new ArrayList<>(categoryFacade.list()),
                new ArrayList<>(operationFacade.listAll())
        );
    }

    protected abstract void writeFile(File file, ExportData data) throws Exception;
}