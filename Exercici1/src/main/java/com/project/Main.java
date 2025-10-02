package com.project;

import java.util.Arrays;
import java.util.List;
import java.util.concurrent.*;

public class Main {

    public static void main(String[] args) {
        ExecutorService executor = Executors.newFixedThreadPool(3);

        List<Double> dataset = Arrays.asList(10.0, 20.0, 30.0, 40.0, 50.0);

        ResultStorage results = new ResultStorage();

        CyclicBarrier barrier = new CyclicBarrier(3, () -> {
            System.out.println("Tots els càlculs han acabat.");
            System.out.println("Suma: " + results.sum);
            System.out.println("Mitjana: " + results.mean);
            System.out.println("Desviació estàndard: " + results.stddev);
        });

        Runnable sumTask = () -> {
            double sum = dataset.stream().mapToDouble(Double::doubleValue).sum();
            results.sum = sum;
            try {
                Thread.sleep(500); // Simular càlcul
                barrier.await();
            } catch (Exception e) {
                e.printStackTrace();
            }
        };

        Runnable meanTask = () -> {
            double mean = dataset.stream().mapToDouble(Double::doubleValue).average().orElse(0);
            results.mean = mean;
            try {
                Thread.sleep(700);
                barrier.await();
            } catch (Exception e) {
                e.printStackTrace();
            }
        };

        Runnable stddevTask = () -> {
            double mean = dataset.stream().mapToDouble(Double::doubleValue).average().orElse(0);
            double variance = dataset.stream()
                    .mapToDouble(n -> (n - mean) * (n - mean))
                    .average()
                    .orElse(0);
            results.stddev = Math.sqrt(variance);
            try {
                Thread.sleep(1000);
                barrier.await();
            } catch (Exception e) {
                e.printStackTrace();
            }
        };

        executor.submit(sumTask);
        executor.submit(meanTask);
        executor.submit(stddevTask);

        executor.shutdown();
    }

    static class ResultStorage {
        volatile double sum = 0;
        volatile double mean = 0;
        volatile double stddev = 0;
    }
}
