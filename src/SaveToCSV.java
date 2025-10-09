import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class SaveToCSV implements Serializable {
    private static final long serialVersionUID = 1L;

    private final List<MediaItem> items = new ArrayList<>();

    /**
     * FUll view of catalog of items
     *
     * @return list that isn't "modified"
     */
    public List<MediaItem> getItems() {
        return Collections.unmodifiableList(items);
    }

    /**
     * Adds items to the catalog
     * @param item book, movie, or album
     */
    public void add(MediaItem item) {
        items.add(item);
    }

    /**
     *
     * @param file is the file its "checking"
     *             if it doesn't exist yet nothing bad will happen. (exception)
     *             if it does exist then it will load that file instead of creating new one.
     * @throws IOException
     */
    public void loadCsvFile(Path file) throws IOException {
        if (Files.notExists(file)) {
            return;
        }
        //  load every line from that "file"
        //each value from list is one line for the CSV
        for (String line : Files.readAllLines(file)) {
            String[] splitLine = line.split(",");// transitions from long string, to separate fields

            // will remove any extra space after commas in case there is trailing ones
            for (int i = 0; i < splitLine.length; i++) {
                splitLine[i] = splitLine[i].trim();
            }

            // ez variable labels for the fields
            String type = splitLine[0]; // check media type
            String id = splitLine[1]; // keep track of what ID is for what media type
            String title = splitLine[2]; // specific titles
            //this makes the CSV look nicer, so it's led with type -> id -> title like DB

            TypeMedia mediaType = TypeMedia.fromString(type);
            // converts from normal string to enum, also allows me to even use the enums available from fromString

            switch (mediaType) {
                case BOOK:
                    String author = splitLine[3];
                    int yearBook = Integer.parseInt(splitLine[4]);
                    int pageCount = Integer.parseInt(splitLine[5]);
                    add(new Book(id, title, author, yearBook, pageCount));
                    break;

                case MOVIE:
                    String director = splitLine[3];
                    int yearMovie = Integer.parseInt(splitLine[4]);
                    int runTimeMinutes = Integer.parseInt(splitLine[5]);
                    add(new Movie(id, title, director, yearMovie, runTimeMinutes));
                    break;

                case ALBUM:
                    String artist = splitLine[3];
                    int yearAlbum = Integer.parseInt(splitLine[4]);
                    int trackCount = Integer.parseInt(splitLine[5]);
                    add(new Album(id, title, artist, yearAlbum, trackCount));
                    break;
            }

        }
    }

    /**
     * Writes the objects to a csv file
     * @param file
     * @throws IOException
     */
    public void saveCSVFile(Path file) throws IOException {
        try (BufferedWriter writer = Files.newBufferedWriter(file)) {
            for (MediaItem item : items) {
                writer.write(item.toCsv());
                writer.newLine();
            }
        }
    }

    /**
     * exports objects to .bin file
     * @param fileBin
     * @throws IOException
     */
    public void exportToBinary(Path fileBin) throws IOException {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(fileBin.toFile()))) {
            oos.writeObject(items);
        }
    }

    /**
     * generates the unique ID for each instance of objects.
     * adds the prefix depending on the media type
     * @param mediaType book, album, movie
     * @return formatted generated ID
     */
    public String genID(TypeMedia mediaType) {
        String prefix = mediaType.idLabel();
        int max = 0;
        for (MediaItem item : items) {
            String id = item.getID();
            if (id != null && id.startsWith(prefix + "-")) {
                String end = id.substring(prefix.length() + 1);
                try {
                    int n = Integer.parseInt(end);
                    if (n > max) max = n;
                } catch (NumberFormatException e) {}
            }
        }
        return String.format("%s-%03d", prefix, max + 1);
    }

}