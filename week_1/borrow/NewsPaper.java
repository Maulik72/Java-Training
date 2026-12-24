package week_1.borrow;
// new feature added new library item newspapers had to write 72 lines
//to add new item no changes in other classes used once in Library app
import java.util.Date;
import java.util.IllformedLocaleException;

public class NewsPaper extends LibraryItem {

    final private Date publishDate;
    private String publisher;
    private int page;

    public NewsPaper(String itemId, String title, Date publishDate, String publisher, int page)
    {
        super(itemId, title);
        if(publishDate == null)
        {
            throw new IllegalArgumentException("invalid date");
        }
        else {
            this.publishDate = publishDate;
            this.setPage(page);
            this.setPublisher(publisher);
        }
    }

    public Date getPublishDate() {
        return publishDate;
    }

    public String getPublisher() {
        return publisher;
    }

    public void setPublisher(String publisher) {
        if(publisher == null  || publisher.isBlank())
        {
            throw new IllegalArgumentException("invalid name");
        }
        else
        {
            this.publisher = publisher;
        }
    }

    public int getPage() {
        return page;
    }

    public void setPage(int page) {
        if(page <=0)
        {
            throw new IllegalArgumentException("Invalid number");
        }
        else
        {
            this.page = page;
        }
    }

    @Override
    public int lateFeeCalculation(int daysLate) {
        if(daysLate <= 0)
        {
            throw new IllformedLocaleException("INVALID DAYS");
        }
        else
        {
            return daysLate*5;
        }
    }
}
