package week_2.Day_5;

import week_2.Day_3.SyncCounter;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class VirtualThreadsExamples {
        public static void main(String[] args) {
            SyncCounter counter = new SyncCounter();
        /*
            second version with newVirtualThreadPerTaskExecutor
        */
            try (ExecutorService ex = Executors.newVirtualThreadPerTaskExecutor())
            {
                int numberOfTasks = 4;
                int numbersOfIncrements = 10000;

                for(int i = 0; i < numberOfTasks; i++)
                {
                    ex.submit(() -> {for(int j =0; j < numbersOfIncrements; j++)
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
