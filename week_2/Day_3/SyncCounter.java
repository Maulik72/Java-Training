package week_2.Day_3;

public class SyncCounter {
    int counter = 0;

    public synchronized void increment()
    {
        counter++;
    }
    public int getCounter(){return counter;}
}
