package com.tigerbank.di;

import com.google.inject.AbstractModule;
import com.tigerbank.repository.*;

public class AppModule extends AbstractModule {
    @Override
    protected void configure() {
        // repositories
        bind(BankAccountRepository.class).to(InMemoryBankAccountRepository.class).asEagerSingleton();
        bind(CategoryRepository.class).to(InMemoryCategoryRepository.class).asEagerSingleton();
        bind(OperationRepository.class).to(InMemoryOperationRepository.class).asEagerSingleton();
    }
}
