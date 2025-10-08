import java.io.Serializable;

/**
 * Abstract class for media items, every media item will have a ID, Title, and year.
 */
public abstract class MediaItem implements Serializable {
    private static final long serialVersionUID = 1L;

    protected String id;
    protected String title;
    protected int year;

    /**
     * Constructor to make media item with ID, title, and year
     * @param ID the unique serial identifier for each media type
     * @param title the name for each media item
     * @param year when it was released, or published if book
     */
    public MediaItem(String ID, String title, int year) {
        this.title = title;
        this.id = ID;
        this.year = year;
    }

    /**
     *
     * @return one line summary() describing the item
     */
    public abstract String summary();

    /**
     *
     * @return media type in CSV file format
     */
    public abstract String csvType();

    /**
     *
     * @return like a toString this will return a CSV formatted string for the media item
     */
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

