package week_1;
public class Member
{
    private int memberId;
    private String name;
    private int activeLoan;
    private int maxLoanLimit;

    public Member(int memberId, String name, int activeLoan, int maxLoanLimit) 
    {
        this.memberId = memberId;
        this.setName(name);
        this.activeLoan = activeLoan;
        this.maxLoanLimit = maxLoanLimit;
    }

    public int getMemberId() 
    {
        return memberId;
    }
    public String getName() 
    {
        return name;
    }
    public int getActiveLoan() 
    {
        return activeLoan;
    }
    public int getMaxLoanLimit() 
    {
        return maxLoanLimit;
    }
    public void setName(String name) 
    {
        if(!name.isEmpty())
        {
            this.name = name;
        }
        else
        {
            System.out.println("invalid argument");
        }
    }

    public boolean isEligible()
    {
        return this.activeLoan < this.maxLoanLimit;
    }

    public void incrementMaxLoanLimit()
    {
        if(this.activeLoan >= 0 && this.activeLoan<this.maxLoanLimit)
        {
            this.maxLoanLimit++;
        }
    }

    public void decrementMaxLoanLimit()
    {
        if(this.activeLoan >= 0 && this.activeLoan<this.maxLoanLimit)
        {
            this.maxLoanLimit--;
        }
    }
}
