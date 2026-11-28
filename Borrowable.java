// A capability, not a kind of item: only things that can be lent out implement it.
public interface Borrowable {
    String getId();
    String getTitle();
    int getFinePerDay();
}
