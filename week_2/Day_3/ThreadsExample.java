package week_2.Day_3;
/*
Example that causes the race condition without synchronized
Cause :- when different threads try to execute increment method at same time
they have different execution stack so Example:-
thread 1 :- increments counter 0 to 1
thread 2 :- increments counter 0 to 1
there can be multiple cases either different thread read value at same time or read different values
them they both can write same value one after another or different values leading to inconsistency ins results
*/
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
