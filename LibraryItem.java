// Abstract parent of every catalogue item: holds what all items share.
public abstract class LibraryItem {
    private final String id;
    private final String title;

    public LibraryItem(String id, String title) {
        this.id = id;
        this.title = title;
    }

    public String getId() { return id; }
    public String getTitle() { return title; }

    // Each subclass says what it is: BOOK, MAGAZINE or REFERENCE.
    public abstract String getTypeName();
}
