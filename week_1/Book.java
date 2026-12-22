import week_2.Day_1.Borrowable;
import week_2.Day_1.LibraryItem;
import week_2.Day_1.Member;

public class Book extends LibraryItem implements Borrowable,Comparable<week_2.Day_1.Book>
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

    public Member getBorrowedBy() {
        return borrowedBy;
    }

    public void setAuthor(String author) 
    {
        if(!author.isEmpty())
        {
            this.author = author;
        }
        else
        {
            System.out.println("invalid type");
        }
    }

    public void setPageCount(int pageCount) 
    {
        if(!(pageCount<0))
        {
            this.pageCount = pageCount;
        }
        else
        {
            System.out.println("invalid argument");
        }
    }

    @Override
    public void borrowItem (Member m) 
    {
        if(super.getIsAvalable())
        {
            this.borrowedBy = m;
            super.setIsAvalable(false);
        }
        else
        {
            System.out.println("book not avalable");
        }
    }

    @Override
    public boolean returnItem() 
    {
        if (this.borrowedBy == null) 
        {
            return false;
        }
        else
        {
            this.borrowedBy = null;
            super.setIsAvalable(true);
            return true;
        }
    }

    @Override
    public int lateFeeCalculation(int daysLate) 
    {
        return daysLate*10;
    }

    @Override
    public int compareTo(week_2.Day_1.Book arg0) {
        return this.getTitle().compareToIgnoreCase(arg0.getTitle());
    }
}                   