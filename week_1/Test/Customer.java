package week_1.Test;

public class Customer {
    private int customerId;
    private String name;
    private int activeRent;
    private int maxRentLimit;
    public int getCustomerId() {
        return customerId;
    }
    public void setCustomerId(int customerId) {
        if(customerId == 0)
        {
            this.customerId = customerId;
        }
        else
        {
            System.out.println("invalid argment");
            return;
        }
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        if(!name.isEmpty())
        {
            this.name = name;
        }
        else
        {
            System.out.println("invalid argument");
            return;
        }
    }
    public int getActiveRent() {
        return activeRent;
    }
    public void setActiveRent(int activeRent) {
        if(activeRent > maxRentLimit)
        {
            System.out.println("max rent limit over bound");
            return;
        }
        else
        {
            this.activeRent = activeRent;
        }
    }
    public int getMaxRentLimit() {
        return maxRentLimit;
    }
    public void setMaxRentLimit(int maxRentLimit) {
        if(maxRentLimit <= activeRent)
        {
            System.out.println("active rent limit overbound");
            return ;
        }
        else
        {
            this.maxRentLimit = maxRentLimit;
        }
    }

    
}
