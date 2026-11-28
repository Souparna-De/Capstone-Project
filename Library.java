import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

// Stores items, members and loans, and applies the borrowing rules.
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

    // Returns the due day of the new loan.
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

    // Returns the new current day.
    public int advance(int days) {
        today += days;
        return today;
    }

    // All items, sorted by ID.
    public List<LibraryItem> inventory() {
        return new ArrayList<>(items.values());
    }

    // Items whose title contains the text (ignoring case), sorted by title then ID.
    public List<LibraryItem> search(String text) {
        String needle = text.toLowerCase();
        List<LibraryItem> result = new ArrayList<>();
        for (LibraryItem item : items.values()) {
            if (item.getTitle().toLowerCase().contains(needle)) {
                result.add(item);
            }
        }
        result.sort(Comparator.comparing(LibraryItem::getTitle)
                .thenComparing(LibraryItem::getId));
        return result;
    }

    // A member's current loans, sorted by due day then item ID.
    public List<Loan> loansOf(String memberId) throws LibraryException {
        if (!members.containsKey(memberId)) throw new MemberNotFoundException(memberId);

        List<Loan> result = new ArrayList<>();
        for (Loan loan : loans) {
            if (loan.getMember().getId().equals(memberId)) {
                result.add(loan);
            }
        }
        result.sort(Comparator.comparingInt(Loan::getDueDay)
                .thenComparing(loan -> loan.getItem().getId()));
        return result;
    }

    // Loans past their due day, sorted by most days late first, then item ID.
    public List<Loan> overdueLoans() {
        List<Loan> result = new ArrayList<>();
        for (Loan loan : loans) {
            if (loan.daysLate(today) > 0) {
                result.add(loan);
            }
        }
        result.sort(Comparator.comparingInt((Loan loan) -> loan.daysLate(today)).reversed()
                .thenComparing(loan -> loan.getItem().getId()));
        return result;
    }

    // The active loan of this item, or null if it is not on loan.
    public Loan findLoan(String itemId) {
        for (Loan loan : loans) {
            if (loan.getItem().getId().equals(itemId)) return loan;
        }
        return null;
    }

    public int getToday() {
        return today;
    }

    private int countLoans(String memberId) {
        int count = 0;
        for (Loan loan : loans) {
            if (loan.getMember().getId().equals(memberId)) count++;
        }
        return count;
    }
}