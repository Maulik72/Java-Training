package week_2.Day_2;

import week_2.Day_1.borrow.Book;

import java.util.*;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public class Solution {
    public static void main(String[] args) {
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

        for (int i = 0; i < 500; i++) {
            String id = String.format("BK-%03d", i);
            String author = authors[random.nextInt(authors.length)];
            String baseTitle = bookTitles[random.nextInt(bookTitles.length)];
            int page = 100 + random.nextInt(800);
            bookList.add(new Book(id, baseTitle, author, page));
        }

        bookList.stream().sorted().forEach(System.out::println);
        Map<String,List<Book>> bookMap = bookList.stream().collect(Collectors.groupingBy(Book::getAuthor));
        Map<Boolean, List<Book>> partBook= bookList.stream().collect(Collectors.partitioningBy(Book::getIsAvailable));

        StringFormatter f = (str) -> str.toUpperCase();

        System.out.println(f.format(bookList.get(1).getAuthor()));
    }
}
