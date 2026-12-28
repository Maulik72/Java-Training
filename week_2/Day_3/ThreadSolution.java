package week_2.Day_3;
/*
solution by making increment method synchronized that only let one thread increment at time
eliminating race condition and dirty reads and writes
*/
public class ThreadSolution {
    public static void main(String[] args) throws Exception {
        SyncCounter c1 = new SyncCounter();

        Thread t1 = new Thread(() -> {
            for (int i = 0; i < 10000 ; i++)
            {
                c1.increment();
            }
        });

        Thread t2 = new Thread(() -> {
            for (int i = 0; i < 10000 ; i++)
            {
                c1.increment();
            }
        });

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println("final count :- "+ c1.counter);
    }
}
