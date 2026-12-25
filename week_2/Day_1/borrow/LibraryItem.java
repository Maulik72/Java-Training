package week_2.Day_1.borrow;

public abstract class LibraryItem
{
    private String itemId;
    private String title;
    private boolean isAvailable = true;

    public LibraryItem(String itemId, String title)
    {
        if(itemId == null || itemId.isBlank())
        {
            throw new IllegalArgumentException("Invalid Item id");
        }
        else
        {
            this.itemId = itemId;
            this.setTitle(title);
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

    public boolean getIsAvailable()
    {
        return this.isAvailable;
    }

    public void setTitle(String title)
    {
        if(title == null || title.isBlank())
        {
            throw new IllegalArgumentException("invalid title");
        }
        else
        {
            this.title = title;
        }
    }

    protected void setIsAvailable(boolean isAvailable)
    {
        this.isAvailable = isAvailable;
    }

    public abstract int lateFeeCalculation(int daysLate);
}
