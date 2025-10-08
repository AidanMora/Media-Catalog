/**
 * A Album media type
 */
public class Album extends MediaItem {
    private static final long serialVersionUID = 1L;

    private String artist;
    private int trackCount;

    /**
     * Constructor for album object
     * @param id the unique serial identifier for each media type
     * @param title the name for each media item
     * @param artist person associated with object
     * @param year when it was released, or published if book
     * @param trackCount amount of tracks, album length
     */
    public Album(String id, String title, String artist, int year, int trackCount){
        super(id, title, year);
        this.artist = artist;
        this.trackCount = trackCount;
    }

    @Override
    /**
     *
     * @return one line summary() describing the item
     */
    public String summary() {
        return String.format("{Album} %s / %s (%d), %d Tracks / ID= %s", title, artist, year, trackCount, id);
    }

    @Override
    /**
     *
     * @return media type in CSV file format
     */
    public String csvType() {
        return "Album";
    }

    @Override
    /**
     *
     * @return like a toString this will return a CSV formatted string for the media item
     */
    public String toCsv(){
        // here is the formatting for the csv file separated by ","
        return String.join(",",
                csvType(),
                id,
                title,
                artist,
                Integer.toString(year),
                Integer.toString(trackCount));
    }

    public String getArtist() {
        return artist;
    }
    public int getTrackCount() {
        return trackCount;
    }
}