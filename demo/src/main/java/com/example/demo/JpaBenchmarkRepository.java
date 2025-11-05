package com.example.demo;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service("jpaRepository") // Give it a specific name
public class JpaBenchmarkRepository implements BenchmarkRepository {

    @Autowired
    private SpringDataJpaRepository repository;

    @Override
    public BenchmarkEntity save(BenchmarkEntity entity) {
        return repository.save(entity);
    }

    @Override
    public Optional<BenchmarkEntity> findById(Long id) {
        return repository.findById(id);
    }

    @Override
    public void saveAll(List<BenchmarkEntity> entities) {
        repository.saveAll(entities);
    }
}
