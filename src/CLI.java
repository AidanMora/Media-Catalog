import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.Scanner;


/**
 * Houses all input/output functionality for the CLI menu
 */
public class CLI {
    private static final Path csvPath = Paths.get("catalog.csv");
    private static final Path binaryPath = Paths.get("catalog.bin");

    public static void main(String[] args) {
        SaveToCSV catalog = new SaveToCSV();

        try {
            catalog.loadCsvFile(csvPath);
        } catch (Exception e) {
            System.err.println("Error :/ \n" + e.getMessage());
        }
        boolean caseLoop = true;
        while (caseLoop) {
            Scanner SC = new Scanner(System.in);

            System.out.println("*Welcome to the Media Catalog*");
            System.out.println("------------------------------\n");

            System.out.println("1. List all items");
            System.out.println("2. Add item (Book, Movie, Album");
            System.out.println("3. Save Catalog to CSV");
            System.out.println("4. Export catalog to binary file");
            System.out.println("5. Exit\n");

            System.out.print("Enter an number: ");

            String answer = SC.nextLine().trim();

            switch (answer) {
                case "1":
                    listAll(catalog);
                    break;
                case "2":
                    addItemCLI(SC, catalog);
                    break;
                case "3":
                    saveCsv(catalog);
                    break;
                case "4":
                    exportBin(catalog);
                    break;
                case "5":
                    System.exit(0);
                default:
                    System.out.println("Invalid input");
            }
        }
        System.out.println("Thanks for using the Media Catalog bye.");
    }

    /**
     * listAll is like SELECT * for the objects, uses Summary()
     * @param catalog
     */
    private static void listAll(SaveToCSV catalog) {
        List<MediaItem> items = catalog.getItems();
        if (items.isEmpty()) {
            System.out.println("There are no items");
            return;
        }
        for (MediaItem item : items) {
            System.out.println(item.summary());
        }
    }

    /**
     * Function to add the item and will create a new object instance
     * Adds it to the list if valid
     * ALso generate unique ID
     * @param SC scanner
     * @param catalog
     */
    private static void addItemCLI(Scanner SC, SaveToCSV catalog) {
        System.out.println("Enter [Book] : [Movie] : [Album]: ");
        String stringType = SC.nextLine().trim();

        TypeMedia type;
        try {
            type = TypeMedia.fromString(stringType);
        } catch (Exception e) {
            System.out.println("Invalid input");
            return;
        }

        String id = catalog.genID(type);

        System.out.println("Enter Title: ");
        String title = SC.nextLine().trim();

        try {
            switch (type) {
                case BOOK:
                    System.out.println("Enter Author: ");
                    String author = SC.nextLine().trim();
                    int yearBook = inputHandler(SC, "Enter Year: ");
                    int pages = inputHandler(SC, "Enter Page Count: ");
                    catalog.add(new Book(id, title, author, yearBook, pages));
                    break;
                case MOVIE:
                    System.out.println("Enter Director: ");
                    String director = SC.nextLine().trim();
                    int yearMovie = inputHandler(SC, "Enter Year: ");
                    int runtimeMinutes = inputHandler(SC, "Enter Runtime (minutes): ");
                    catalog.add(new Movie(id, title, director, yearMovie, runtimeMinutes));
                    break;
                case ALBUM:
                    System.out.println("Enter Artist: ");
                    String artist = SC.nextLine().trim();
                    int yearAlbum = inputHandler(SC, "Enter Year: ");
                    int trackCount = inputHandler(SC, "Enter Track Count: ");
                    catalog.add(new Album(id, title, artist, yearAlbum, trackCount));
                    break;
            }
            System.out.println("Item added");
            System.out.println("ID: " + id);
        } catch (NumberFormatException numberFormatException) {
            System.out.println("Invalid input");
        }
    }

    /**
     * Save that instance of the catalog to catalog.csv
     * @param catalog
     */
    private static void saveCsv(SaveToCSV catalog) {
        try {
            catalog.saveCSVFile(csvPath);
            System.out.println("Items saved to: " + csvPath);
        } catch (Exception e) {
            System.out.println("Error Saving: " +e.getMessage() + ":/" );
        }
    }

    /**
     * Exports the catalog to a .bin file
     * @param catalog
     */
    private static void exportBin(SaveToCSV catalog) {
        try {
            catalog.exportToBinary(binaryPath);
            System.out.println("Items saved to: " + binaryPath);
        } catch (Exception e) {
            System.out.println("Error Saving: " +e.getMessage() + ":/" );
        }
    }

    /**
     * helper method, to print the number input from the user
     * if it's not an int it will through exception
     * @param SC scanner
     * @param message message prior to the input
     * @return value entered by user
     */
    private static int inputHandler(Scanner SC, String message) {
        System.out.println(message);
        String s = SC.nextLine().trim();
        return Integer.parseInt(s);
    }

}
