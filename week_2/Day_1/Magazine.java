package week_2.Day_1;

public class Magazine extends LibraryItem
{
    private int issueNumber;
    private String publisher;
    
    public Magazine(String itemId, String title, String publisher, int issueNumber) throws InvalidIssueNumberException{
        super(itemId, title);
        this.setPublisher(publisher);
        if(issueNumber <=0)
        {
            throw new InvalidIssueNumberException("issuenumber cant be 0 or less than 0");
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
            throw new IllegalArgumentException("Publisher cant be Empty");
        }
    }
    
}
