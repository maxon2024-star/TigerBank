package com.tigerbank.repository;

import com.tigerbank.domain.Category;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

public class InMemoryCategoryRepository implements CategoryRepository {
    private final Map<String, Category> map = new ConcurrentHashMap<>();

    @Override
    public Category save(Category category) {
        map.put(category.getId(), category);
        return category;
    }

    @Override
    public Optional<Category> findById(String id) { return Optional.ofNullable(map.get(id)); }

    @Override
    public Collection<Category> findAll() { return Collections.unmodifiableCollection(map.values()); }

    @Override
    public void deleteById(String id) { map.remove(id); }

    @Override
    public void clear() { map.clear(); }
}
