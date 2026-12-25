package week_2.Day_3;
//Example that causes the race condition without synchronized
public class ThreadsExample {
    public static void main(String[] args) throws Exception{
        Counter c1 = new Counter();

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

        System.out.println("final count :- "+ c1.count);
    }
}
