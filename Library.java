import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

// Holds the catalogue, members, active loans and today's day. All the rules live here
// (or in Member / Loan / items). No input or output in this class.
public class Library {
    private final Map<String, LibraryItem> items = new TreeMap<>(); // sorted by ID
    private final Map<String, Member> members = new TreeMap<>();
    private final List<Loan> loans = new ArrayList<>();
    private int today = 0;

    public void addItem(LibraryItem item) {
        items.put(item.getId(), item);
    }

    public void addMember(Member member) {
        members.put(member.getId(), member);
    }

    public int borrow(String memberId, String itemId) throws LibraryException {
        LibraryItem item = items.get(itemId);
        if (item == null) throw new ItemNotFoundException(itemId);

        Member member = members.get(memberId);
        if (member == null) throw new MemberNotFoundException(memberId);

        if (!(item instanceof Borrowable)) {
            throw ItemNotAvailableException.notBorrowable(itemId);
        }
        if (findLoan(itemId) != null) {
            throw ItemNotAvailableException.onLoan(itemId);
        }
        if (countLoans(memberId) >= member.getMaxItems()) {
            throw new BorrowLimitExceededException(memberId, member.getMaxItems());
        }

        Loan loan = new Loan((Borrowable) item, member, today);
        loans.add(loan);
        return loan.getDueDay();
    }

    // Returns the fine owed (0 if none).
    public int returnItem(String itemId) throws LibraryException {
        if (!items.containsKey(itemId)) throw new ItemNotFoundException(itemId);

        Loan loan = findLoan(itemId);
        if (loan == null) throw new ItemNotOnLoanException(itemId);

        loans.remove(loan);
        return loan.fine(today);
    }

    public int advance(int days) {
        today += days;
        return today;
    }

    // All items, sorted by ID.
    public List<LibraryItem> inventory() {
        return new ArrayList<>(items.values());
    }

    // The active loan of this item, or null if it is not on loan.
    public Loan findLoan(String itemId) {
        for (Loan loan : loans) {
            if (loan.getItem().getId().equals(itemId)) return loan;
        }
        return null;
    }

    private int countLoans(String memberId) {
        int count = 0;
        for (Loan loan : loans) {
            if (loan.getMember().getId().equals(memberId)) count++;
        }
        return count;
    }

    public int getToday() { return today; }
}
