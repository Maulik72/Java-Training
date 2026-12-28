package week_2.Day_4;

import week_2.Day_3.SyncCounter;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class ExecutorServiceDemo {
    public static void main(String[] args) {
        SyncCounter counter = new SyncCounter();
        /*
            Picked thread pool size based on cpu cores as these operations does not involve i/o so each thread
            can execute on separate core without waiting or switching and all core can be utilized
            in i/o bound task Threads spend time waiting for i/o operation so in that condition thread pool
            are made bigger than core count of core
        */
        try (ExecutorService ex = Executors.newFixedThreadPool(12))
        {
            int numberOfTasks = 4;
            int numbersOfIncrements = 10000;

            for(int i = 0; i <= numberOfTasks; i++)
            {
                ex.submit(() -> {for(int j =0; j <= numbersOfIncrements; j++)
                {
                    counter.increment();
                }
                });
            }

            ex.shutdown();
            ex.awaitTermination(1, TimeUnit.MINUTES);

            System.out.println("Expected :- " + numberOfTasks*numbersOfIncrements);
            System.out.println("Actual :- " + counter.getCounter());
        }
        catch (InterruptedException e)
        {
            System.out.println(e.getMessage());
        }
    }
}
