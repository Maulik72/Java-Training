package week_1.Test.rent;

public abstract class Vehical
{
    final private String vehicalId;
    private String vehicalName;
    private boolean isAvalable = true;

    public String getVehicalId() {
        return vehicalId;
    }
    public String getVehicalName() {
        return vehicalName;
    }
    public boolean isAvalable() {
        return isAvalable;
    }

    public Vehical(String vehicalId, String vehicalName)
    {
        if(vehicalId == null || vehicalId.isBlank())
        {
            throw new IllegalArgumentException("Invalid Vehical id");
        }
        else
        {
            this.vehicalId = vehicalId;
            this.setVehicalName(vehicalName);
        }
    }

    public void setVehicalName(String vehicalName) {
        if(vehicalName == null || vehicalName.isBlank())
        {
            throw new IllegalArgumentException("Vehical Name can not be Empty");
        }
        else{
            this.vehicalName = vehicalName;
        }
    }

    protected void setAvalable(boolean isAvalable) {
        this.isAvalable = isAvalable;
    }

    public abstract int rentCalculation(int days);
}
