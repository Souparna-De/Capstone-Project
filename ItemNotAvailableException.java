// Used for both "is on loan" and "cannot be borrowed" (same exception, different message).
public class ItemNotAvailableException extends LibraryException {
    public ItemNotAvailableException(String message) {
        super(message);
    }

    public static ItemNotAvailableException onLoan(String itemId) {
        return new ItemNotAvailableException(itemId + " is on loan");
    }

    public static ItemNotAvailableException notBorrowable(String itemId) {
        return new ItemNotAvailableException(itemId + " cannot be borrowed");
    }
}
