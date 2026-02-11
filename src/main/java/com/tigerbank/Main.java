package com.tigerbank;

import com.google.inject.Guice;
import com.google.inject.Injector;
import com.tigerbank.app.ConsoleApp;   // <- правильный импорт
import com.tigerbank.di.AppModule;

public class Main {
    public static void main(String[] args) {
        Injector injector = Guice.createInjector(new AppModule());
        ConsoleApp app = injector.getInstance(ConsoleApp.class);
        app.run();
    }
}
