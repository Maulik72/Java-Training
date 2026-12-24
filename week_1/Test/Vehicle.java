package week_1.Test.rent;

public abstract class Vehicle
{
    final private String vehicleId;
    private String vehicleName;
    private boolean isAvailable = true;

    public String getVehicleId() {
        return vehicleId;
    }
    public String getVehicleNameName() {
        return vehicleName;
    }
    public boolean isAvailable() {
        return isAvailable;
    }

    public Vehicle(String vehicleId, String vehicleName)
    {
        if(vehicleId == null || vehicleId.isBlank())
        {
            throw new IllegalArgumentException("Invalid Vehicle id");
        }
        else
        {
            this.vehicleId = vehicleId;
            this.setVehicleName(vehicleName);
        }
    }

    public void setVehicleName(String vehicleName) {
        if(vehicleName == null || vehicleName.isBlank())
        {
            throw new IllegalArgumentException("Vehicle Name can not be Empty");
        }
        else{
            this.vehicleName = vehicleName;
        }
    }

    protected void setisAvailable(boolean isAvailable) {
        this.isAvailable = isAvailable;
    }

    public abstract int rentCalculation(int days);
}
