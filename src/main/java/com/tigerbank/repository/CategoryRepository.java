package com.tigerbank.repository;

import com.tigerbank.domain.Category;

import java.util.Collection;
import java.util.Optional;

public interface CategoryRepository {
    Category save(Category category);
    Optional<Category> findById(String id);
    Collection<Category> findAll();
    void deleteById(String id);
    void clear();
}
