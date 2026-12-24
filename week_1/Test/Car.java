package week_1.Test.rent;

import week_1.Test.Customer;
import week_1.Test.Rentable;


public class Car extends Vehical implements Rentable, Comparable<Car>{

    private String modelName;
    private String number;
    private Customer rentedBy;

    public Car(String modelName, String number, Customer rentedBy, String vehicalId , String vehicalName)
    {
        super(vehicalId, vehicalName);
        this.setModelName(modelName);
        this.setNumber(number);
        if (rentedBy != null)
        {
            this.rentVehical(rentedBy);
        }

    }

    public String getModelName() {
        return modelName;
    }
    public String getNumber() {
        return number;
    }
    public Customer getRentedBy() {
        return rentedBy;
    }

    public void setModelName(String modelName) {
        if(modelName == null || modelName.isBlank())
        {
            throw new IllegalArgumentException("Invalid model name");
        }
        else{
            this.modelName = modelName;
        }
    }

    public void setNumber(String number) {
        if(number == null || number.isBlank())
        {
            throw new IllegalArgumentException("Invalid Number");
        }
        else{
            this.number = number;
        }
    }

    @Override
    public int rentCalculation(int days) {
         if(days <= 0)
         {
             throw new IllegalArgumentException("Days shoould be postive");
         }
         else {
             return days * 1000;
         }
    }

    @Override
    public boolean rentVehical(Customer c) {
        if(super.isAvalable() && c.isEligible())
        {
            this.rentedBy = c;
            super.setAvalable(false);
            c.setActiveRent(c.getActiveRent()+1);
            return true;
        }
        else{
            return false;
        }
        
    }

    @Override
    public boolean returnVehical(Customer c) {
        if(super.isAvalable() == true)
        {
            return false;
        }
        else{
            this.rentedBy = null;
            super.setAvalable(true);
            c.setActiveRent(c.getActiveRent()-1);
            return true;
        }
    }

    @Override
    public int compareTo(Car arg0) {
        return super.getVehicalId().compareToIgnoreCase(arg0.getVehicalId());
    }
}
