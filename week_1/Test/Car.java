package week_1.Test.rent;

import week_1.Test.Customer;
import week_1.Test.Rentable;


public class Car extends Vehicle implements Rentable, Comparable<Car>{

    private String modelName;
    private String number;
    private Customer rentedBy;

    public Car(String modelName, String number, Customer rentedBy, String vehicleId, String vehicleName)
    {
        super(vehicleId, vehicleName);
        this.setModelName(modelName);
        this.setNumber(number);
        if (rentedBy != null)
        {
            this.rentVehicle(rentedBy);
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
             throw new IllegalArgumentException("Days should be positive");
         }
         else {
             return days * 1000;
         }
    }

    @Override
    public boolean rentVehicle(Customer c) {
        if(super.isAvailable() && c.isEligible())
        {
            this.rentedBy = c;
            super.setisAvailable(false);
            c.setActiveRent(c.getActiveRent()+1);
            return true;
        }
        else{
            return false;
        }
        
    }

    @Override
    public boolean returnVehicle(Customer c) {
        if(super.isAvailable() == true)
        {
            return false;
        }
        else{
            this.rentedBy = null;
            super.setisAvailable(true);
            c.setActiveRent(c.getActiveRent()-1);
            return true;
        }
    }

    @Override
    public int compareTo(Car arg0) {
        return super.getVehicleId().compareToIgnoreCase(arg0.getVehicleId());
    }
}
