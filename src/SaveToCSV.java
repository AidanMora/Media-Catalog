import java.io.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class SaveToCSV implements Serializable {
    private static final long serialVersionUID = 1L;

    private final List<MediaItem> items = new ArrayList<>();

    /**
     * FUll view of catalog of items
     * @return list that isn't "modified"
     */
    public List<MediaItem> getItems() {
        return Collections.unmodifiableList(items);
    }

    public void add(MediaItem item){
        items.add(item);
    }


}