package com.tigerbank.app.command;

public interface Command {
    void execute() throws Exception;
    String getDescription();
}