package week_1;
import week_1.borrow.Book;
import java.util.ArrayList;
import java.util.List;

public class Library
{
    public static void main(String[] args) {
        List<Book> lib = new ArrayList<>();
        lib.add(new Book("BK-001","Hk","MK",100));
        lib.add(new Book("BK-002","Hk","MK",100));
    }
}