public class Movie extends MediaItem {
    private static final long serialVersionUID = 1L;

    private String director;
    private int runtimeMinutes;

    public Movie(String id, String title, String director, int year, int runtimeMinutes) {
        super(id, title, year);
        this.director = director;
        this.runtimeMinutes = runtimeMinutes;
    }

    @Override
    public String summary() {
        return String.format("{Movie} %s / %s (%d), %d Minutes / ID= %s", title, director, year, runtimeMinutes, id);
    }

    @Override
    public String csvType(){
        return "Movie";
    }

    @Override
    public String toCsv(){
        return String.join(",",
                csvType(),
                id,
                title,
                director,
                Integer.toString(year),
                Integer.toString(runtimeMinutes));
    }

    public String getDirector() {
        return director;
    }
    public int getRuntimeMinutes() {
        return runtimeMinutes;
    }
}