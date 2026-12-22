import week_2.Day_1.LibraryItem;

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
        if(!publisher.isEmpty())
        {
            this.publisher = publisher;
        }
        else
        {
            System.out.println("invalid paremeter");
        }
    }
    
}
