package com.tigerbank.factory;

import com.tigerbank.domain.Category;
import com.tigerbank.domain.CategoryType;
import java.util.UUID;

public class CategoryFactory {
    public Category create(CategoryType type, String name) {
        return new Category(UUID.randomUUID().toString(), type, name);
    }
}