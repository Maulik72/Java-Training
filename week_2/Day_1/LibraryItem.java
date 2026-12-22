package week_2.Day_1;

public abstract class LibraryItem
{
    private String itemId;
    private String title;
    private boolean isAvailable = true;

    public LibraryItem(String itemId, String title)
    {
        if(!itemId.isEmpty())
        {
            this.itemId = itemId;
            this.setTitle(title);
        }
        else
        {
            throw new IllegalArgumentException("Item id cant be null");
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
            throw new IllegalArgumentException("Title can't be empty");
        }
    }

    public boolean getIsAvalable()
    {
        return this.isAvailable;
    }

    protected void setIsAvalable(boolean isAvalable)
    {
        this.isAvailable = isAvalable;
    }

    public abstract int lateFeeCalculation(int daysLate);
}
