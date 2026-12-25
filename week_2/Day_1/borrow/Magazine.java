package week_2.Day_1.borrow;

import week_1.borrow.LibraryItem;
import week_2.Day_1.InvalidIssueNumberException;

public class Magazine extends LibraryItem
{
    private int issueNumber;
    private String publisher;

    public Magazine(String itemId, String title, String publisher, int issueNumber) throws InvalidIssueNumberException {
        super(itemId, title);
        this.setPublisher(publisher);
        if(issueNumber <= 0)
        {
            throw new InvalidIssueNumberException("Invalid Issue Number");
        }
        else
        {
            this.issueNumber = issueNumber;
        }
    }

    @Override
    public int lateFeeCalculation(int daysLate) {
        return daysLate*15;
    }

    public int getIssueNumber() {
        return issueNumber;
    }

    public String getPublisher() {
        return publisher;
    }
    public void setPublisher(String publisher)
    {
        if(publisher == null || publisher.isBlank())
        {
            throw new IllegalArgumentException("Invalid publisher name");
        }
        else
        {
            this.publisher = publisher;
        }
    }

}
