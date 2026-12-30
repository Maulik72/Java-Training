package week_2.Day_5;

import week_2.Day_3.SyncCounter;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class ExecutorServiceDemoWithSecondWorker {
    public static void main(String[] args) {
        SyncCounter sharedCounter = new SyncCounter();

        try (ExecutorService ex = Executors.newFixedThreadPool(12)) {
            int numberOfTasks = 4;
            int numbersOfIncrements = 10000;

            Runnable incrementWorker = () -> {
                for (int j = 0; j < numbersOfIncrements; j++) {
                    sharedCounter.increment();
                }
            };

            Runnable secondWorker = () -> {
                for (int j = 0; j < numbersOfIncrements; j++) {
                    sharedCounter.increment();
                }
            };

            for (int i = 0; i < numberOfTasks; i++) {
                ex.submit(incrementWorker);
                ex.submit(secondWorker);
            }

            ex.shutdown();

            if (!ex.awaitTermination(1, TimeUnit.MINUTES)) {
                ex.shutdownNow();
            }

            int totalExpected = (numberOfTasks * 2) * numbersOfIncrements;
            System.out.println("Expected :- " + totalExpected);
            System.out.println("Actual :- " + sharedCounter.getCounter());

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("Execution interrupted: " + e.getMessage());
        }
    }
}
