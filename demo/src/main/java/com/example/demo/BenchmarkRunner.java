package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

@Component
public class BenchmarkRunner implements CommandLineRunner {

    @Autowired
    @Qualifier("jpaRepository")
    private BenchmarkRepository jpaRepo;

    @Autowired
    @Qualifier("myBatisRepository") 
    private BenchmarkRepository myBatisRepo;

    @Autowired
    @Qualifier("jdbcRepository")
    private BenchmarkRepository jdbcRepo;

    private List<String> summaryLines = new ArrayList<>();

    @Override
    public void run(String... args) throws Exception {
        System.out.println("=========================================");
        System.out.println("🚀 STARTING ORM BENCHMARK 🚀");
        System.out.println("(SQL logs will print below as tests run...)");
        System.out.println("=========================================");

        runSingleInsertTest();
        runSingleReadTest();
        runBatchInsertTest();

        
        System.out.println("\n\n=========================================");
        System.out.println("🏁 BENCHMARK COMPLETE - FINAL RESULTS 🏁");
        System.out.println("=========================================");

        System.out.println("+-------------------+---------------+-------------+");
        System.out.println("| Test Name         | Framework     | Time (ms)   |"); 
        System.out.println("+-------------------+---------------+-------------+");
        
        for (String line : summaryLines) {
            System.out.println(line); 
        }
        
        System.out.println("+-------------------+---------------+-------------+");
        System.out.println("\n(Scroll up to see SQL logs for query count analysis)");
    }

    private void runSingleInsertTest() {
        System.out.println("\n--- Running TEST 1: Single Insert ---");

        // JPA Test
        long startTime = System.nanoTime();
        jpaRepo.save(new BenchmarkEntity("JPA User", "Some data"));
        long endTime = System.nanoTime();
        long jpaTime = TimeUnit.NANOSECONDS.toMillis(endTime - startTime);
        summaryLines.add(String.format("| Single Insert     | JPA           | %-11d |", jpaTime));

        // MyBatis Test
        startTime = System.nanoTime();
        myBatisRepo.save(new BenchmarkEntity("MyBatis User", "Some data"));
        endTime = System.nanoTime();
        long myBatisTime = TimeUnit.NANOSECONDS.toMillis(endTime - startTime);
        summaryLines.add(String.format("| Single Insert     | MyBatis       | %-11d |", myBatisTime));
        
        // JDBC Test
        startTime = System.nanoTime();
        jdbcRepo.save(new BenchmarkEntity("JDBC User", "Some data"));
        endTime = System.nanoTime();
        long jdbcTime = TimeUnit.NANOSECONDS.toMillis(endTime - startTime);
        summaryLines.add(String.format("| Single Insert     | JDBC          | %-11d |", jdbcTime));
    }

    private void runSingleReadTest() {
        jdbcRepo.save(new BenchmarkEntity("Test User", "Data to find"));
        
        System.out.println("\n--- Running TEST 2: Single Read (Find By ID) ---");
        long recordIdToFind = 1L; 

        // JPA Test
        long startTime = System.nanoTime();
        jpaRepo.findById(recordIdToFind);
        long endTime = System.nanoTime();
        long jpaTime = TimeUnit.NANOSECONDS.toMillis(endTime - startTime);
        summaryLines.add(String.format("| Single Read       | JPA           | %-11d |", jpaTime));

        // MyBatis Test
        startTime = System.nanoTime();
        myBatisRepo.findById(recordIdToFind);
        endTime = System.nanoTime();
        long myBatisTime = TimeUnit.NANOSECONDS.toMillis(endTime - startTime);
        summaryLines.add(String.format("| Single Read       | MyBatis       | %-11d |", myBatisTime));

        // JDBC Test
        startTime = System.nanoTime();
        jdbcRepo.findById(recordIdToFind);
        endTime = System.nanoTime();
        long jdbcTime = TimeUnit.NANOSECONDS.toMillis(endTime - startTime);
        summaryLines.add(String.format("| Single Read       | JDBC          | %-11d |", jdbcTime));
    }

    private void runBatchInsertTest() {
        System.out.println("\n--- Running TEST 3: Batch Insert (1000 records) ---");
        int BATCH_SIZE = 1000;
        
        // JPA Test
        List<BenchmarkEntity> jpaEntities = new ArrayList<>();
        for (int i = 0; i < BATCH_SIZE; i++) {
            jpaEntities.add(new BenchmarkEntity("JPA Batch " + i, "data"));
        }
        
        long startTime = System.nanoTime();
        jpaRepo.saveAll(jpaEntities);
        long endTime = System.nanoTime();
        long jpaTime = TimeUnit.NANOSECONDS.toMillis(endTime - startTime);
        summaryLines.add(String.format("| Batch Insert (1k) | JPA           | %-11d |", jpaTime));

        // MyBatis Test 
        List<BenchmarkEntity> myBatisEntities = new ArrayList<>();
        for (int i = 0; i < BATCH_SIZE; i++) {
            myBatisEntities.add(new BenchmarkEntity("MyBatis Batch " + i, "data"));
        }

        startTime = System.nanoTime();
        myBatisRepo.saveAll(myBatisEntities); 
        endTime = System.nanoTime();
        long myBatisTime = TimeUnit.NANOSECONDS.toMillis(endTime - startTime);
        summaryLines.add(String.format("| Batch Insert (1k) | MyBatis       | %-11d |", myBatisTime));

        // JDBC Test
        List<BenchmarkEntity> jdbcEntities = new ArrayList<>();
        for (int i = 0; i < BATCH_SIZE; i++) {
            jdbcEntities.add(new BenchmarkEntity("JDBC Batch " + i, "data"));
        }

        startTime = System.nanoTime();
        jdbcRepo.saveAll(jdbcEntities); 
        endTime = System.nanoTime();
        long jdbcTime = TimeUnit.NANOSECONDS.toMillis(endTime - startTime);
        summaryLines.add(String.format("| Batch Insert (1k) | JDBC          | %-11d |", jdbcTime));
    }
}