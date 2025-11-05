package com.example.demo;

import java.util.List;
import java.util.Optional;

// The common interface for all our tests
public interface BenchmarkRepository {
    // Test 1: Save a single entity
    BenchmarkEntity save(BenchmarkEntity entity);

    // Test 2: Find a single entity by ID
    Optional<BenchmarkEntity> findById(Long id);

    // Test 3: Save a batch of entities
    void saveAll(List<BenchmarkEntity> entities);
}
