package week_1.Test;

public abstract class Vehical {
    final private String vehicalId;
    private String vehicalName;
    private boolean isAvalable = true;

    public Vehical(String vehicalId, String vehicalName, boolean isAvalable)
    {
        if(vehicalId.isEmpty())
        {
            throw new IllegalArgumentException("Vehical id can't be empty");
        }
        else
        {
            this.vehicalId = vehicalId;
            this.setVehicalName(vehicalName);
            this.setAvalable(isAvalable);
        }
    }
    public String getVehicalId() {
        return vehicalId;
    }
    public String getVehicalName() {
        return vehicalName;
    }
    public void setVehicalName(String vehicalName) {
        if(!vehicalName.isEmpty())
        {
            this.vehicalName = vehicalName;
        }
        else{
            throw new IllegalArgumentException("Vehical Name can not be Empty");
        }
    }
    public boolean isAvalable() {
        return isAvalable;
    }
    protected  void setAvalable(boolean isAvalable) {
        this.isAvalable = isAvalable;
    }

    public abstract int rentCalculation(int days);
}
