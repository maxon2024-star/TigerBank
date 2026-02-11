package com.tigerbank.service;

import com.tigerbank.domain.Category;
import com.tigerbank.domain.CategoryType;
import com.tigerbank.repository.CategoryRepository;
import com.google.inject.Inject;

import java.util.Collection;
import java.util.Optional;

public class CategoryService {
    private final CategoryRepository repo;

    @Inject
    public CategoryService(CategoryRepository repo) {
        this.repo = repo;
    }

    public Category create(CategoryType type, String name) {
        Category c = new Category(type, name);
        return repo.save(c);
    }

    public Optional<Category> getById(String id) { return repo.findById(id); }

    public Collection<Category> list() { return repo.findAll(); }

    public void rename(String id, String newName) {
        repo.findById(id).ifPresent(c -> { c.setName(newName); repo.save(c); });
    }

    public void delete(String id) { repo.deleteById(id); }
}
