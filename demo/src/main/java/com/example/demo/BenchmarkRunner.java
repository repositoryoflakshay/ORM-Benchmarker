package com.example.demo;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class BenchmarkRunner implements CommandLineRunner {

    @Autowired
    @Qualifier("jpaRepository")
    private BenchmarkRepository jpaRepo;

    @Autowired
    @Qualifier("jdbcRepository")
    private BenchmarkRepository jdbcRepo;

    // 1. Create a List to store the final summary lines
    private List<String> summaryLines = new ArrayList<>();

    @Override
    public void run(String... args) throws Exception {
        System.out.println("=========================================");
        System.out.println("🚀 STARTING ORM BENCHMARK 🚀");
        System.out.println("(SQL logs will print below as tests run...)");
        System.out.println("=========================================");

        // --- Run all tests ---
        runSingleInsertTest();
        runSingleReadTest();
        runBatchInsertTest(); // The 1000 SQL logs for JPA will still print here

        // --- All tests are done. Now, print the final summary. ---
        
        System.out.println("\n\n=========================================");
        System.out.println("🏁 BENCHMARK COMPLETE - FINAL RESULTS 🏁");
        System.out.println("=========================================");

        // 4. Print the formatted summary table
        System.out.println("+-------------------+---------------+-------------+");
        System.out.println("| Test Name         | ORM Type      | Time (ms)   |");
        System.out.println("+-------------------+---------------+-------------+");
        
        for (String line : summaryLines) {
            System.out.println(line); // Print each formatted result line
        }
        
        System.out.println("+-------------------+---------------+-------------+");
        System.out.println("\n(Scroll up to see SQL logs for query count analysis)");
    }

    private void runSingleInsertTest() {
        System.out.println("\n--- Running TEST 1: Single Insert ---");

        // --- JPA Test ---
        long startTime = System.nanoTime();
        jpaRepo.save(new BenchmarkEntity("JPA User", "Some data"));
        long endTime = System.nanoTime();
        long jpaTime = TimeUnit.NANOSECONDS.toMillis(endTime - startTime);
        
        // 2. Add result to summary list instead of printing
        summaryLines.add(String.format("| Single Insert     | JPA           | %-11d |", jpaTime));

        // --- JDBC Test ---
        startTime = System.nanoTime();
        jdbcRepo.save(new BenchmarkEntity("JDBC User", "Some data"));
        endTime = System.nanoTime();
        long jdbcTime = TimeUnit.NANOSECONDS.toMillis(endTime - startTime);

        // 2. Add result to summary list
        summaryLines.add(String.format("| Single Insert     | JDBC          | %-11d |", jdbcTime));
    }

    private void runSingleReadTest() {
        // First, create a record to find
        jdbcRepo.save(new BenchmarkEntity("Test User", "Data to find"));
        
        System.out.println("\n--- Running TEST 2: Single Read (Find By ID) ---");

        // --- JPA Test ---
        long startTime = System.nanoTime();
        jpaRepo.findById(1L); // Assumes ID is 1 (H2 will start at 1)
        long endTime = System.nanoTime();
        long jpaTime = TimeUnit.NANOSECONDS.toMillis(endTime - startTime);

        // 3. Add to summary
        summaryLines.add(String.format("| Single Read       | JPA           | %-11d |", jpaTime));

        // --- JDBC Test ---
        startTime = System.nanoTime();
        jdbcRepo.findById(1L); // Assumes ID is 1
        endTime = System.nanoTime();
        long jdbcTime = TimeUnit.NANOSECONDS.toMillis(endTime - startTime);
        
        // 3. Add to summary
        summaryLines.add(String.format("| Single Read       | JDBC          | %-11d |", jdbcTime));
    }

    private void runBatchInsertTest() {
        System.out.println("\n--- Running TEST 3: Batch Insert (1000 records) ---");
        int BATCH_SIZE = 1000;
        
        // --- JPA Test ---
        List<BenchmarkEntity> jpaEntities = new ArrayList<>();
        for (int i = 0; i < BATCH_SIZE; i++) {
            jpaEntities.add(new BenchmarkEntity("JPA Batch " + i, "data"));
        }
        
        long startTime = System.nanoTime();
        jpaRepo.saveAll(jpaEntities);
        long endTime = System.nanoTime();
        long jpaTime = TimeUnit.NANOSECONDS.toMillis(endTime - startTime);

        // 3. Add to summary
        summaryLines.add(String.format("| Batch Insert (1k) | JPA           | %-11d |", jpaTime));


        // --- JDBC Test ---
        List<BenchmarkEntity> jdbcEntities = new ArrayList<>();
        for (int i = 0; i < BATCH_SIZE; i++) {
            jdbcEntities.add(new BenchmarkEntity("JDBC Batch " + i, "data"));
        }

        startTime = System.nanoTime();
        jdbcRepo.saveAll(jdbcEntities);
        endTime = System.nanoTime();
        long jdbcTime = TimeUnit.NANOSECONDS.toMillis(endTime - startTime);

        // 3. Add to summary
        summaryLines.add(String.format("| Batch Insert (1k) | JDBC          | %-11d |", jdbcTime));
    }
}
