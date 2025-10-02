public class Book extends MediaItem {
    private static final long serialVersionUID = 1L;

    private String author;
    private int pageCount;

    public Book(String id, String title, String author, int year, int pageCount){
        super(id, title, year);
        this.author = author;
        this.pageCount = pageCount;
    }

    @Override
    public String summary() {
        return String.format("{Book} %s / %s (%d), %d Pages / ID= %s", title, author, year, pageCount, id);
    }

    @Override
    public String csvType() {
        return "Book";
    }

    @Override
    public String toCsv(){
        // here is the formatting for the csv file separated by ","
        return String.join(",",
                csvType(),
                id,
                title,
                author,
                Integer.toString(year),
                Integer.toString(pageCount));
    }

    public String getAuthor() {
        return author;
    }
    public int getPageCount() {
        return pageCount;
    }
}