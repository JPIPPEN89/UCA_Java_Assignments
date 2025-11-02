package program3;

public class Wave extends WavePlayer implements Sounds
{
    protected String title;
    protected String match;

    public void print()
    {
        System.out.println("Title: " + title);
        System.out.println("File Name: " + getFileName());
    }

    public void setTitle(String title)
    {
        this.title = title;
    }

    public String getTitle()
    {
        return title;
    }


}
