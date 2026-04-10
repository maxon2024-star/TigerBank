package com.tigerbank.service.facade;

import com.tigerbank.domain.Category;
import com.tigerbank.domain.CategoryType;
import com.tigerbank.factory.CategoryFactory;
import com.tigerbank.repository.CategoryRepository;
import com.google.inject.Inject;

import java.util.Collection;

public class CategoryFacade {
    private final CategoryRepository repo;
    private final CategoryFactory factory;

    @Inject
    public CategoryFacade(CategoryRepository repo, CategoryFactory factory) {
        this.repo = repo;
        this.factory = factory;
    }

    public Category createCategory(CategoryType type, String name) {
        Category category = factory.create(type, name);
        return repo.save(category);
    }

    public Collection<Category> list() {
        return repo.findAll();
    }
}