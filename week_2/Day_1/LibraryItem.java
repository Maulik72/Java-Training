package week_2.Day_1;

import java.util.Optional;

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

    public Optional<String> getItemId()
    {
        return Optional.ofNullable(this.itemId);
    }

    public Optional<String> getTitle()
    {
        return Optional.ofNullable(this.title);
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
