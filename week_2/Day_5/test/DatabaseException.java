package week_2.Day_5.test;

public class DatabaseException extends RuntimeException {
    public DatabaseException(String msg, Throwable cause)
    {
        super(msg,cause);
    }
}
