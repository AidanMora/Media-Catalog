/**
 * Enumerator with ID label which will helps, with making Serials
 */
public enum TypeMedia {
    ALBUM("Album", "AL"),
    MOVIE("Movie", "MV"),
    BOOK("Book", "BK");

    private final String fileName;
    private final String idLabel;

    /**
     *
     * @param fileName the name of file saved
     * @param idLabel the label abbreviation with number
     */
    TypeMedia(String fileName, String idLabel) {
        this.fileName = fileName;
        this.idLabel = idLabel;
    }

    public String csvName() {
        return fileName;
    }
    public String idLabel() {
        return idLabel;
    }

    /**
     * The logic for checking if the media type entered by the user is valid or not
     * If it isn't an exception is thrown.
     * @param s String parameter (whatever the user is entering)
     * @return returns null? I am not entirely sure why it must return something there.
     */
    public static TypeMedia fromString(String s) {
        String input = (s == null) ? "" : s.trim(); // in case of null, and it still trims
        for (TypeMedia media : TypeMedia.values()) {
            if (media.csvName().equalsIgnoreCase(input) || media.name().equalsIgnoreCase(input)) {
                return media;
            }

        }
        throw new IllegalArgumentException("Invalid Media Type: " + s  + "\n(Must be Movie|Album|Book) :)");
    }
}