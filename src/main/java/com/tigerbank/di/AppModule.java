package com.tigerbank.di;

import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.dataformat.yaml.YAMLFactory;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.google.inject.AbstractModule;
import com.google.inject.Provides;
import com.google.inject.Singleton;
import com.google.inject.name.Named;
import com.tigerbank.app.command.*;
import com.tigerbank.repository.*;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;

public class AppModule extends AbstractModule {
    @Override
    protected void configure() {
        // Репозитории
        bind(BankAccountRepository.class).to(InMemoryBankAccountRepository.class).asEagerSingleton();
        bind(CategoryRepository.class).to(InMemoryCategoryRepository.class).asEagerSingleton();
        bind(OperationRepository.class).to(InMemoryOperationRepository.class).asEagerSingleton();

        // Утилиты
        bind(Scanner.class).toInstance(new Scanner(System.in));
    }

    @Provides
    @Singleton
    @Named("jsonMapper")
    ObjectMapper provideJsonMapper() {
        ObjectMapper mapper = new ObjectMapper();
        mapper.registerModule(new JavaTimeModule());
        mapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
        mapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
        return mapper;
    }

    @Provides
    @Singleton
    @Named("yamlMapper")
    ObjectMapper provideYamlMapper() {
        ObjectMapper mapper = new ObjectMapper(new YAMLFactory());
        mapper.registerModule(new JavaTimeModule());
        mapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
        mapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
        return mapper;
    }

    @Provides
    @Singleton
    Map<String, Command> provideCommands(
            ListAccountsCommand listAcc,
            CreateAccountCommand createAcc,
            ListCategoriesCommand listCat,
            CreateCategoryCommand createCat,
            CreateOperationCommand createOp,
            ListOperationsCommand listOp,
            AnalyticsCommand analytics,
            ExportCommand exportData, // <-- Добавили Экспорт
            ImportCommand importData,
            RecalculateBalancesCommand recalc
    ) {
        Map<String, Command> map = new LinkedHashMap<>();
        map.put("1", listAcc);
        map.put("2", createAcc);
        map.put("3", listCat);
        map.put("4", createCat);
        map.put("5", createOp);
        map.put("6", listOp);
        map.put("7", analytics);
        map.put("8", exportData);
        map.put("9", importData);
        map.put("10", recalc);
        return map;
    }
}