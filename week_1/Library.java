import week_2.Day_1.Book;

import java.util.ArrayList;
import java.util.List;
import java.util.Date;

public class Library {
    public static void main(String args[])
    {
        Date d = new Date();
        Book b1 = new Book(0, "rajesh", d, "thriller");
        Student s1 = new Student(1, "kartik", "cse", 6);
        Teacher t1 = new Teacher(2, "java", "computer science", "cse");
        
        b1.setBookId(10);
        s1.setName("aman");
        t1.setCourse("eletrical");public void incrementMaxLoanLimit()
        {
            if(this.activeLoan >= 0 && this.activeLoan<this.maxLoanLimit)
            {
                this.maxLoanLimit++;
            }
        }

        System.out.println(b1);
        System.out.println(s1);
        System.out.println(t1);

        L1 l = new L1("hello","world");
        System.out.println(l);

        List<Student> sList = new ArrayList<>();
        
    }
}
