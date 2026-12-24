package week_1;
import week_1.borrow.Book;
import week_1.borrow.LibraryItem;
import week_1.borrow.Magazine;
import week_1.borrow.NewsPaper;

import java.util.*;
import java.util.stream.Collectors;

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
        
        // use of array list because it allows random[index based] access
        List<Book> bookList = new ArrayList<Book>();
        Random random = new Random();
        
        for(int i = 0; i <500; i++)
        {
            String id = String.format("BK-%03d",i);
            String author = authors[random.nextInt(authors.length)];
            String baseTitle = bookTitles[random.nextInt(bookTitles.length)];
            int page = 100 + random.nextInt(800);
            bookList.add(new Book(id, baseTitle, author, page));
        }

        //using comparable to sort by title
        //Collections.sort(bookList);

        System.out.println(bookList);

        //using custom comparator that compares the author name
        Collections.sort(bookList, new Comparator<Book>() {
            @Override
            public int compare(Book arg0, Book arg1) {
                // TODO Auto-generated method stub
                return arg0.getAuthor().compareTo(arg1.getAuthor());
            }
        });

        System.out.println(bookList);

        //using custom comparator to sort by page count
        Collections.sort(bookList, new Comparator<Book>() {
            @Override
            public int compare(Book arg0, Book arg1) {
                // TODO Auto-generated method stub
                return arg0.getPageCount()-arg1.getPageCount();
            }
        });

        System.out.println(bookList);

        bookList.remove(1);

        /*
            Liner search is slower it takes O(n) time
            Binary search is faster it takes O(logn) time
            Binary search takes less time because data is sorted
            and number of elements that need to be searched with each
            iteration get half there is other searching algorithm to
            jump sort O(logn) and trinary search gives faster search but
            needs sorted data and multi threading in some case
        */
        String search = "BK-049";
        boolean flag = false;
        
        for(Book b: bookList)
        {
            if(b.getItemId().equals(search))
            {
                flag = true;
                break;
            }
        }
        if(flag)
        {
            System.out.println("found the key");
        }
        else
        {
            System.out.println("key not found");
        }

        //Method overriding example
        LibraryItem l1 = new Book("BK-1", "harry potter", "Jk-rowling", 700);
        LibraryItem l2 = new Magazine("MG-01", "pengiun", "artictic", 007);

        System.out.println("Method overriding method call");
        System.out.println(l1.lateFeeCalculation(10));
        System.out.println(l2.lateFeeCalculation(10));


        // hash map allows faster lookup insert and remove operations
        /*
        HashMap :- stores key-value pairs,keys are unique, values can repeat,
        allows one null key and multiple null values,Uses put() method.

        HashSet :- Stores only unique elements,No duplicate elements allowed,
        Allows only one null value,Uses add() method.

        Arraylist :- element stored in continuous memory, no Extra memory uses , inserting is time
        and resource consuming because elements needs to be shifted, allows random access.

        linked list :-elemets are not stored in continuous memory, uses extra memory to store reference
        of next or previous node, inserting elements are less resource consuming because only reference need
        to be changed, does not allow random access.
        */
        Map<String,List<Book>> bookMap = new HashMap<>();
        
        bookMap = bookList.stream().collect(Collectors.groupingBy(Book::getAuthor));

        bookMap.forEach((key, value) -> System.out.println(key + " = " + value));

        Date d = new Date();
        NewsPaper na = new NewsPaper("NW-1","Sandesh",d,"Sandeshnews",6);
        System.out.println(na.lateFeeCalculation(5));
        Set<Book>bookSet = new TreeSet<>();
        for(int i = 0; i <500; i++)
        {
            String id = String.format("BK-%03d",i);
            String author = authors[random.nextInt(authors.length)];
            String baseTitle = bookTitles[random.nextInt(bookTitles.length)];
            int page = 100 + random.nextInt(800);
            bookSet.add(new Book(id, baseTitle, author, page));
        }
        System.out.println(bookSet.contains(new Book("BK-002", "HarryPotter", "tolstoy",800)));
    }
}
