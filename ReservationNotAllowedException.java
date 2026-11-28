// Thrown when a reservation breaks a reservation rule.
public class ReservationNotAllowedException extends LibraryException {
    public ReservationNotAllowedException(String message) {
        super(message);
    }

    public static ReservationNotAllowedException available(String itemId) {
        return new ReservationNotAllowedException(itemId + " is available");
    }

    public static ReservationNotAllowedException alreadyHolds(String memberId, String itemId) {
        return new ReservationNotAllowedException(memberId + " already has " + itemId);
    }

    public static ReservationNotAllowedException alreadyReserved(String memberId, String itemId) {
        return new ReservationNotAllowedException(memberId + " already reserved " + itemId);
    }
}