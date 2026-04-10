package com.tigerbank.service.io;

import com.tigerbank.domain.*;
import java.util.ArrayList;
import java.util.List;

public class ExportData {
    public List<BankAccount> accounts = new ArrayList<>();
    public List<Category> categories = new ArrayList<>();
    public List<Operation> operations = new ArrayList<>();

    public ExportData() {}
    public ExportData(List<BankAccount> a, List<Category> c, List<Operation> o) {
        this.accounts = a; this.categories = c; this.operations = o;
    }
}