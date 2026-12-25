package week_2.Day_1;

import week_2.Day_1.borrow.Book;
import week_2.Day_1.borrow.Magazine;
import week_2.Day_1.borrow.LibraryItem;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.List;
import java.util.Random;
import java.util.TreeSet;
import java.util.stream.Collectors;
import java.util.Set;

public class LibraryApp 
{
    public static void main(String[] args)
    {
        String[] authors = {
            "William Shakespeare", "Jane Austen", "Charles Dickens", 
            "Mark Twain", "Agatha Christie", "George Orwell", 
            "Fyodor Dostoevsky", "Leo Tolstoy", "Ernest Hemingway", 
            "Virginia Woolf", "Gabriel García Márquez", "Haruki Murakami", 
            "Toni Morrison", "Rabindranath Tagore", "R.K. Narayan"
        };
        
        String[] bookTitles = {
            "To Kill a Mockingbird",
            "1984",
            "The Great Gatsby",
            "Pride and Prejudice",
            "The Catcher in the Rye",
            "The Hobbit",
            "Fahrenheit 451",
            "Jane Eyre",
            "Animal Farm",
            "Brave New World",
            "The Lord of the Rings",
            "Moby-Dick",
            "War and Peace",
            "Crime and Punishment",
            "The Odyssey",
            "The Brothers Karamazov",
            "Wuthering Heights",
            "The Alchemist",
            "The Kite Runner",
            "The Book Thief"};
        try {
            // use of array list because it allows random[index based] access
            List<Book> bookList = new ArrayList<Book>();
            Random random = new Random();

            for (int i = 0; i < 500; i++) {
                String id = String.format("BK-%03d", i);
                String author = authors[random.nextInt(authors.length)];
                String baseTitle = bookTitles[random.nextInt(bookTitles.length)];
                int page = 100 + random.nextInt(800);
                bookList.add(new Book(id, baseTitle, author, page));
            }

            //using comparable to sort by title
            //Collections.sort(bookList);

            //using custom comparator that compares the author name
            Collections.sort(bookList, new Comparator<Book>() {
                @Override
                public int compare(Book arg0, Book arg1) {
                    // TODO Auto-generated method stub
                    return arg0.getAuthor().compareTo(arg1.getAuthor());
                }
            });

            //using custom comparator to sort by page count
            Collections.sort(bookList, new Comparator<Book>() {
                @Override
                public int compare(Book arg0, Book arg1) {
                    // TODO Auto-generated method stub
                    return arg0.getPageCount() - arg1.getPageCount();
                }
            });


            // liner search (slow) but works even on unsorted data
            String search = "BK-049";
            boolean flag = false;

            for (Book b : bookList) {
                if (b.getItemId().equals(search)) {
                    flag = true;
                    break;
                }
            }
            if (flag) {
                System.out.println("found the key");
            } else {
                System.out.println("key not found");
            }

            //method overloading example
            LibraryItem l1 = new Book("BK-1", "harry potter", "Jk-rowling", 700);
            try {
                week_1.borrow.LibraryItem l2 = new Magazine("MG-01", "pengiun", "artictic", 007);
                System.out.println("over loded method call");
                System.out.println(l1.lateFeeCalculation(10));
                System.out.println(l2.lateFeeCalculation(10));

            } catch (Exception E) {
                System.out.println(E.getMessage());
            }

            // hash map allows faster lookup insert and remove operations
            Map<String, List<Book>> bookMap = new HashMap<>();

            bookMap = bookList.stream().collect(Collectors.groupingBy(Book::getAuthor));

            bookMap.forEach((key, value) -> System.out.println(key + " = " + value));

            Set<Book> bookSet = new TreeSet<>();
            Book b1 = new Book("BK-001", "HarryPotter", "J-K.rowling", 700);
            Book b2 = b1;
            bookSet.add(b1);
            bookSet.add(b2);
            System.out.println(bookSet.contains(new Book("BK-002", "HarryPotter", "tolstoy", 800)));

            try(BufferedReader br = new BufferedReader(new InputStreamReader(System.in)))
            {
                System.out.println(br.read());
            }
        }
        catch(Exception E)
        {
            E.printStackTrace();
        }
    }
}
