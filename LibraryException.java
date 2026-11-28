// Base of all our exceptions, so the command loop needs just one catch.
public abstract class LibraryException extends Exception {
    public LibraryException(String message) {
        super(message);
    }
}
