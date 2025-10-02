package com.project;

import java.util.concurrent.*;
import java.util.*;

public class Main {

    public static void main(String[] args) {
        ExecutorService executor = Executors.newFixedThreadPool(3);

        List<String> partialResults = Collections.synchronizedList(new ArrayList<>());

        CyclicBarrier barrier = new CyclicBarrier(3, () -> {
            // Aquesta tasca es llança quan els 3 fils arriben a la barrera
            System.out.println("Tots els microserveis han acabat. Combinant resultats...");
            String finalResult = String.join(" | ", partialResults);
            System.out.println("Resultat final: " + finalResult);
        });

        Runnable microservice1 = () -> {
            try {
                Thread.sleep(1000);
                String result = "Resultat Microservei 1";
                partialResults.add(result);
                System.out.println("Microservei 1 completat.");
                barrier.await();
            } catch (Exception e) {
                e.printStackTrace();
            }
        };

        Runnable microservice2 = () -> {
            try {
                Thread.sleep(1500);
                String result = "Resultat Microservei 2";
                partialResults.add(result);
                System.out.println("Microservei 2 completat.");
                barrier.await();
            } catch (Exception e) {
                e.printStackTrace();
            }
        };

        Runnable microservice3 = () -> {
            try {
                Thread.sleep(2000);
                String result = "Resultat Microservei 3";
                partialResults.add(result);
                System.out.println("Microservei 3 completat.");
                barrier.await();
            } catch (Exception e) {
                e.printStackTrace();
            }
        };

        executor.submit(microservice1);
        executor.submit(microservice2);
        executor.submit(microservice3);

        executor.shutdown();
    }
}
