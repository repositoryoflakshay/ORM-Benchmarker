package com.example.demo;

import org.springframework.data.jpa.repository.JpaRepository;

// This is the auto-magic Spring Data JPA interface
public interface SpringDataJpaRepository extends JpaRepository<BenchmarkEntity, Long> {
}
