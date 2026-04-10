package com.tigerbank.app.command;

import com.tigerbank.service.BalanceRecalculator;
import com.google.inject.Inject;

public class RecalculateBalancesCommand implements Command {
    private final BalanceRecalculator recalculator;

    @Inject
    public RecalculateBalancesCommand(BalanceRecalculator recalculator) {
        this.recalculator = recalculator;
    }

    @Override
    public void execute() {
        recalculator.fullRecalculate();
        System.out.println("Balances recalculated successfully.");
    }

    @Override
    public String getDescription() { return "Recalculate balances"; }
}