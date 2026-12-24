package week_1.Test;

public abstract class Vehical {
    private String vehicalId;
    private String vehicalName;
    private boolean isAvalable = true;

    public Vehical(String vehicalId, String vehicalName, boolean isAvalable)
    {
        this.setVehicalName(vehicalName);
        this.setAvalable(isAvalable);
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
            System.out.println("invalid argument");
            return;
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
