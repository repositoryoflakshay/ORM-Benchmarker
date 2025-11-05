package com.example.demo;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data               // Adds getters, setters, toString, etc.
@NoArgsConstructor  // A no-args constructor, which JPA needs
@Entity             // Mark this as a JPA entity
public class BenchmarkEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String data;

    public BenchmarkEntity(String name, String data) {
        this.name = name;
        this.data = data;
    }
}
