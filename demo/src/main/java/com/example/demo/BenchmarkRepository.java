package com.example.demo;

import java.util.List;
import java.util.Optional;

public interface BenchmarkRepository { // Interface for test
    BenchmarkEntity save(BenchmarkEntity entity); // It saves a single entity (test 1)

    Optional<BenchmarkEntity> findById(Long id); // It finds a single entity by ID (test 2)

    void saveAll(List<BenchmarkEntity> entities); // It saves a batch of entities (it is the test 3 of testing)
}
