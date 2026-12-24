package week_1;
public abstract class LibraryItem
{
    private String itemId;
    private String title;
    private boolean isAvalable = true;

    public LibraryItem(String itemId, String title)
    {
        if(!itemId.isEmpty() && !title.isEmpty())
        {
            this.itemId = itemId;
            this.title = title;
        }
        else
        {
            System.out.println("illigal argument");
        }
    }

    public String getItemId()
    {
        return this.itemId;
    }

    public String getTitle()
    {
        return this.title;
    }

    public void setTitle(String title)
    {
        if(!title.isEmpty())
        {
            this.title = title;
        }
        else
        {
            System.out.println("blank update not allowed");
        }
    }

    public boolean getIsAvalable()
    {
        return this.isAvalable;
    }

    protected void setIsAvalable(boolean isAvalable)
    {
        this.isAvalable = isAvalable;
    }

    public abstract int lateFeeCalculation(int daysLate);
}
