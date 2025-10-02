public enum TypeMedia {
    ALBUM("Album", "AL"),
    MOVIE("Movie", "MV"),
    BOOK("Book", "BK");

    private final String fileName;
    private final String idLabel;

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
        for (TypeMedia media : TypeMedia.values()) {
            if (media.idLabel.equalsIgnoreCase(s)) {
                return media;
            }
            throw new IllegalArgumentException("Invalid Media Type: " + s  + "\n(Must be Movie|Album|Book) :)");

        }
        return null; // not sure why I needed a return statement here
                    // but it gave error until I returned null?
    }
}