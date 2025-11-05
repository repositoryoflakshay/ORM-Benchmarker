package com.example.demo;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Service;

@Service("jdbcRepository") // Give it a specific name
public class JdbcBenchmarkRepository implements BenchmarkRepository {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Override
    public BenchmarkEntity save(BenchmarkEntity entity) {
        // H2 will auto-generate the ID
        jdbcTemplate.update("INSERT INTO benchmark_entity (name, data) VALUES (?, ?)",
                entity.getName(), entity.getData());
        // For simplicity, we won't fetch the generated ID.
        // In a real app, you would. For a benchmark, this is fine.
        return entity; 
    }

    @Override
    public Optional<BenchmarkEntity> findById(Long id) {
        try {
            BenchmarkEntity entity = jdbcTemplate.queryForObject(
                    "SELECT id, name, data FROM benchmark_entity WHERE id = ?",
                    new Object[]{id},
                    new BenchmarkEntityRowMapper()
            );
            return Optional.ofNullable(entity);
        } catch (Exception e) {
            return Optional.empty();
        }
    }

    // This is the *correct* way to do batch inserts in JDBC
    @Override
    public void saveAll(List<BenchmarkEntity> entities) {
        jdbcTemplate.batchUpdate(
                "INSERT INTO benchmark_entity (name, data) VALUES (?, ?)",
                entities,
                100, // Batch size
                (PreparedStatement ps, BenchmarkEntity entity) -> {
                    ps.setString(1, entity.getName());
                    ps.setString(2, entity.getData());
                });
    }

    // A helper class to map a SQL row to our Java object
    private static class BenchmarkEntityRowMapper implements RowMapper<BenchmarkEntity> {
        @Override
        public BenchmarkEntity mapRow(ResultSet rs, int rowNum) throws SQLException {
            BenchmarkEntity entity = new BenchmarkEntity();
            entity.setId(rs.getLong("id"));
            entity.setName(rs.getString("name"));
            entity.setData(rs.getString("data"));
            return entity;
        }
    }
}
