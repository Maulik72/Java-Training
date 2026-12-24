package week_1.Test;

public class Customer {

    final private int customerId;
    private String name;
    private int activeRent;
    private int maxRentLimit;
    private boolean eligible = true;

    public int getCustomerId() {
        return customerId;
    }
    public String getName() {
        return name;
    }
    public int getMaxRentLimit() {
        return maxRentLimit;
    }
    public int getActiveRent() {return activeRent;}
    public boolean isEligible() {
        return this.activeRent < this.maxRentLimit;
    }

    public Customer(int customerId, String name, int activeRent ,int maxRentLimit)
    {
        if(customerId <= 0)
        {
            throw new IllegalArgumentException("Customer id can't be 0 or Negative");
        }
        else
        {
            this.customerId = customerId;
            this.setName(name);
            this.setActiveRent(activeRent);
            this.setMaxRentLimit(maxRentLimit);

        }
    }

    public void setName(String name)
    {
        if(name == null || name.isBlank())
        {
            throw new IllegalArgumentException("Invalid name");
        }
        else
        {
            this.name = name;
        }
    }

    public void setActiveRent(int activeRent)
    {
        if(activeRent > maxRentLimit || activeRent <0)
        {
            throw new IllegalArgumentException("Invalid Active rent");
        }
        else
        {
            this.activeRent = activeRent;
        }
    }

    public void setMaxRentLimit(int maxRentLimit) {
        if(maxRentLimit <= 0 || maxRentLimit < this.activeRent)
        {
            throw new IllegalArgumentException("Invalid Max rent limit");
        }
        else
        {
            this.maxRentLimit = maxRentLimit;
        }
    }
}
