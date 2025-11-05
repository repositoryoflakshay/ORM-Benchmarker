package com.example.demo;

import org.springframework.data.jpa.repository.JpaRepository;

public interface SpringDataJpaRepository extends JpaRepository<BenchmarkEntity, Long> {
}
