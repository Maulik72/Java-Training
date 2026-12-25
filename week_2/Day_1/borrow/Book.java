package week_2.Day_1.borrow;

import week_2.Day_1.Borrowable;
import week_2.Day_1.Member;

import java.util.Optional;

public class Book extends LibraryItem implements Borrowable//,Comparable<Book>
{
    private String author;
    private int pageCount;
    private Member borrowedBy;

    public Book (String itemId, String title, String author, int pageCount)
    {
        super(itemId, title);
        this.setAuthor(author);
        this.setPageCount(pageCount);
    }

    public String getAuthor() {
        return author;
    }

    public int getPageCount() {
        return pageCount;
    }

    //use of optional
    public Optional<Member> getBorrowedBy() {
        return Optional.ofNullable(this.borrowedBy);
    }

    public void setAuthor(String author)
    {
        if(author == null || author.isBlank())
        {
            throw new IllegalArgumentException("Invalid author name");
        }
        else
        {
            this.author = author;
        }
    }

    public void setPageCount(int pageCount)
    {
        if(pageCount <= 0)
        {
            throw new IllegalArgumentException("invalid page count");
        }
        else
        {
            this.pageCount = pageCount;
        }
    }

    @Override
    public boolean borrowItem (Member m)
    {
        if(super.getIsAvailable() && m.isEligible())
        {
            this.borrowedBy = m;
            super.setIsAvailable(false);
            m.setActiveLoan(m.getActiveLoan()+1);
            return  true;
        }
        else
        {
            return false;
        }
    }

    @Override
    public boolean returnItem(Member m)
    {
        if(super.getIsAvailable())
        {
            return false;
        }
        else
        {
            this.borrowedBy = null;
            super.setIsAvailable(true);
            m.setActiveLoan(m.getActiveLoan()-1);
            return true;
        }
    }

    @Override
    public int lateFeeCalculation(int daysLate)
    {
        if(daysLate < 0)
        {
            throw new IllegalArgumentException("invalid days count");
        }
        else {
            return daysLate * 10;
        }
    }

    /*
    left method blank internally due to doubt

    @Override
    public int compareTo(Book arg0) {
    }
     */

    @Override
    public String toString() {
        return "[Book ID :- "+this.getItemId()+"] [Book Title :- "+this.getTitle()+"] [Book Author Name :-"+this.getAuthor()+"]";
    }
}