package week_1.Test;

public class Car extends Vehical implements Rentable, Comparable<Car>{

    private String modelName;
    private String number;
    private Customer rentedBy;

    public Car(String modelName, String number, Customer rentedBy, String vehicalId , String vehicalName,boolean isAvalable)
    {
        super(vehicalId, vehicalName, isAvalable);
        this.setModelName(modelName);
        this.setNumber(number);
        this.setRentedBy(rentedBy);
    }
    public String getModelName() {
        return modelName;
    }
    public void setModelName(String modelName) {
        if(!modelName.isEmpty())
        {
            this.modelName = modelName;
        }
        else{
            System.out.println("invalis argument");
            return;
        }
    }
    public String getNumber() {
        return number;
    }
    public void setNumber(String number) {
        if(!number.isEmpty())
        {
            this.number = number;
        }
        else{
            System.out.println("invalis argument");
            return;
        }
    }
    public Customer getRentedBy() {
        return rentedBy;
    }
    public void setRentedBy(Customer rentedBy) {
        this.rentedBy = rentedBy;
    }
    @Override
    public int rentCalculation(int days) {
        return days*1000;
    }

    @Override
    public void rentVehical(Customer c) {
        if(super.isAvalable())
        {
            this.rentedBy = c;
            super.setAvalable(false);
        }
        else{
            System.out.println("vehical not avalible");
            return;
        }
        
    }

    @Override
    public boolean returnVehical() {
        if(super.isAvalable() == false)
        {
            return false;
        }
        else{
            this.rentedBy = null;
            super.setAvalable(false);
        }
    }

    @Override
    public int compareTo(Car arg0) {
        return super.getVehicalId().compareToIgnoreCase(arg0.getVehicalId());
    }
}
