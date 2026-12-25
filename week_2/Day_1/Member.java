package week_2.Day_1;

public class Member
{
    private int memberId;
    private String name;
    private int activeLoan = 0;
    private int maxLoanLimit;

    public Member(int memberId, String name, int maxLoanLimit)
    {
        if(memberId <= 0)
        {
            throw new IllegalArgumentException("invalid member id");
        }
        else {
            this.memberId = memberId;
            this.setName(name);
            this.setmaxLoanLimit(maxLoanLimit);
        }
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

    public boolean isEligible()
    {
        return this.activeLoan < this.maxLoanLimit;
    }

    public void setName(String name)
    {
        if(name == null || name.isBlank())
        {
            throw  new IllegalArgumentException("invalid name");
        }
        else
        {
            this.name = name;
        }
    }

    public void setmaxLoanLimit(int maxLoanLimit)
    {
        if(maxLoanLimit <=0)
        {
            throw new IllegalArgumentException("invalid value");
        }
        else if(maxLoanLimit<this.activeLoan)
        {
            throw new LoanLimitException("Max Loan limit can't be greater than Active Loan");
        }
        else
        {
            this.maxLoanLimit = maxLoanLimit;
        }
    }

    public void setActiveLoan(int activeLoan)
    {
        if(activeLoan < 0)
        {
            throw new IllegalArgumentException("invalid amount");
        }
        else if (activeLoan>this.maxLoanLimit)
        {
            throw new LoanLimitException("Active loan can't exceed max Loan");
        }
        else
        {
            this.activeLoan = activeLoan;
        }
    }
}
