package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service("myBatisRepository") 
public class MyBatisBenchmarkRepository implements BenchmarkRepository {

    @Autowired
    private BenchmarkMapper mapper; 

    @Override
    public BenchmarkEntity save(BenchmarkEntity entity) {
        mapper.save(entity);
        return entity;
    }

    @Override
    public Optional<BenchmarkEntity> findById(Long id) {
        return mapper.findById(id);
    }

    @Override
    public void saveAll(List<BenchmarkEntity> entities) {
        for (BenchmarkEntity entity : entities) {
            mapper.save(entity);
        }
    }
}
