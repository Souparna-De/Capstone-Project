import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

// Step 10: borrow, return with fines, and ADVANCE. Errors are still plain text; step 11 turns them into exceptions.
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

    public String borrow(String memberId, String itemId) {
        LibraryItem item = items.get(itemId);
        if (item == null) return "ERROR item " + itemId + " not found";

        Member member = members.get(memberId);
        if (member == null) return "ERROR member " + memberId + " not found";

        if (!(item instanceof Borrowable)) return "ERROR " + itemId + " cannot be borrowed";
        if (findLoan(itemId) != null) return "ERROR " + itemId + " is on loan";
        if (countLoans(memberId) >= member.getMaxItems()) {
            return "ERROR " + memberId + " has reached the limit of " + member.getMaxItems();
        }

        Loan loan = new Loan((Borrowable) item, member, today);
        loans.add(loan);
        return "OK due on day " + loan.getDueDay();
    }

    public String returnItem(String itemId) {
        if (!items.containsKey(itemId)) return "ERROR item " + itemId + " not found";

        Loan loan = findLoan(itemId);
        if (loan == null) return "ERROR " + itemId + " is not on loan";

        loans.remove(loan);
        return "OK fine " + loan.fine(today);
    }

    public String advance(int days) {
        today += days;
        return "OK today is day " + today;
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
}