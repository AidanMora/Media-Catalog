public class Album extends MediaItem {
    private static final long serialVersionUID = 1L;

    private String artist;
    private int trackCount;

    public Album(String id, String title, String artist, int year, int trackCount){
        super(id, title, year);
        this.artist = artist;
        this.trackCount = trackCount;
    }

    @Override
    public String summary() {
        return String.format("{Album} %s / %s (%d), %d Tracks / ID= %s", title, artist, year, trackCount, id);
    }

    @Override
    public String csvType() {
        return "Album";
    }

    @Override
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