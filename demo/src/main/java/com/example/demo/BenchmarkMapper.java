package com.example.demo;

import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Options;
import org.apache.ibatis.annotations.Select;

import java.util.Optional;

@Mapper 
public interface BenchmarkMapper {

    @Insert("INSERT INTO benchmark_entity (name, data) VALUES (#{name}, #{data})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    void save(BenchmarkEntity entity);

    @Select("SELECT id, name, data FROM benchmark_entity WHERE id = #{id}")
    Optional<BenchmarkEntity> findById(Long id);

}
