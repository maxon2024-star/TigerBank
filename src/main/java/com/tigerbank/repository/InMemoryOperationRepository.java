package com.tigerbank.repository;

import com.tigerbank.domain.Operation;

import java.time.LocalDate;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

public class InMemoryOperationRepository implements OperationRepository {
    private final Map<String, Operation> map = new ConcurrentHashMap<>();

    @Override
    public Operation save(Operation op) {
        map.put(op.getId(), op);
        return op;
    }

    @Override
    public Optional<Operation> findById(String id) { return Optional.ofNullable(map.get(id)); }

    @Override
    public Collection<Operation> findAll() { return Collections.unmodifiableCollection(map.values()); }

    @Override
    public Collection<Operation> findByPeriod(LocalDate from, LocalDate to) {
        return map.values().stream()
                .filter(o -> !o.getDate().isBefore(from) && !o.getDate().isAfter(to))
                .collect(Collectors.toList());
    }

    @Override
    public void deleteById(String id) { map.remove(id); }

    @Override
    public void clear() { map.clear(); }
}
