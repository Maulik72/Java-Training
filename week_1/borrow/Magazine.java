package week_1.borrow;
public class Magazine extends LibraryItem
{
    private int issueNumber;
    private String publisher;
    
    public Magazine(String itemId, String title, String publisher, int issueNumber) {
        super(itemId, title);
        this.setPublisher(publisher);
        if(issueNumber <=0)
        {
            System.out.println("issue number cant be 0 or less than 0");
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
