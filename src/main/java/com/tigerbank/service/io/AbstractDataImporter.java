package com.tigerbank.service.io;

import com.tigerbank.domain.*;
import com.tigerbank.service.facade.*;
import java.io.File;
import java.util.Objects;

public abstract class AbstractDataImporter {
    protected final BankAccountFacade accountFacade;
    protected final CategoryFacade categoryFacade;
    protected final OperationFacade operationFacade;

    public AbstractDataImporter(BankAccountFacade accountFacade,
                                CategoryFacade categoryFacade,
                                OperationFacade operationFacade) {
        this.accountFacade = accountFacade;
        this.categoryFacade = categoryFacade;
        this.operationFacade = operationFacade;
    }

    // Тот самый Шаблонный метод
    public final void importData(File file) throws Exception {
        System.out.println("Начинаем импорт из файла: " + file.getName());
        ExportData data = parseFile(file); // Абстрактный шаг парсинга
        restoreData(data);                 // Общий шаг обработки
        System.out.println("Импорт успешно завершен.");
    }

    protected abstract ExportData parseFile(File file) throws Exception;

    private void restoreData(ExportData data) {
        // Восстановление счетов
        for (BankAccount acc : data.accounts) {
            boolean exists = accountFacade.list().stream()
                    .anyMatch(a -> a.getName().equalsIgnoreCase(acc.getName()));
            if (!exists) {
                // ИСПОЛЬЗУЕМ getInitialBalance() вместо getBalance(),
                // иначе при добавлении операций суммы удвоятся!
                accountFacade.createAccount(acc.getName(), acc.getInitialBalance());
            }
        }
        // Восстановление категорий
        for (Category cat : data.categories) {
            boolean exists = categoryFacade.list().stream()
                    .anyMatch(c -> c.getName().equalsIgnoreCase(cat.getName()) && c.getType() == cat.getType());
            if (!exists) categoryFacade.createCategory(cat.getType(), cat.getName());
        }
        // Восстановление операций
        for (Operation op : data.operations) {
            boolean exists = operationFacade.listAll().stream()
                    .anyMatch(o -> o.getBankAccountId().equals(op.getBankAccountId()) &&
                            o.getDate().equals(op.getDate()) &&
                            o.getAmount() == op.getAmount() &&
                            Objects.equals(o.getDescription(), op.getDescription()));
            if (!exists) operationFacade.createOperation(op.getType(), op.getBankAccountId(),
                    op.getAmount(), op.getDate(), op.getCategoryId(), op.getDescription());
        }
    }
}