package com.project;

import java.util.concurrent.*;

public class Main {

    public static void main(String[] args) {
        int parkingSpots = 3;
        int totalCars = 10;

        ParkingLot parkingLot = new ParkingLot(parkingSpots);

        ExecutorService executor = Executors.newFixedThreadPool(5);

        for (int i = 1; i <= totalCars; i++) {
            final int carId = i;
            executor.submit(() -> {
                try {
                    parkingLot.enter(carId);
                    Thread.sleep((long)(Math.random() * 3000)); // Temps dins l'aparcament
                    parkingLot.exit(carId);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            });
        }

        executor.shutdown();
    }
}

class ParkingLot {
    private final Semaphore spots;

    public ParkingLot(int capacity) {
        this.spots = new Semaphore(capacity);
    }

    public void enter(int carId) throws InterruptedException {
        System.out.println("Cotxe " + carId + " intentant entrar...");
        spots.acquire();
        System.out.println("Cotxe " + carId + " ha entrat a l'aparcament.");
    }

    public void exit(int carId) {
        System.out.println("Cotxe " + carId + " surt de l'aparcament.");
        spots.release();
    }
}