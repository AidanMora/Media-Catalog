import java.io.Serializable;


public abstract class MediaItem implements Serializable {
    private static final long serialVersionUID = 1L;

    protected String id;
    protected String title;
    protected int year;

    public MediaItem(String ID, String title, int year) {
        this.title = title;
        this.id = ID;
        this.year = year;
    }

    public abstract String summary();

    public abstract String csvType();

    public abstract String toCsv();

    public String getID() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title){
        this.title = title;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }


}

