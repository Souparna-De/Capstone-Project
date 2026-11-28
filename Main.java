import java.util.List;
import java.util.Scanner;

// Reads one command per line and prints the result of each.
// Exceptions are caught here, in the command loop.
public class Main {
    private static final Library library = new Library();

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        while (in.hasNextLine()) {
            String line = in.nextLine().trim();
            if (line.isEmpty()) continue;
            try {
                execute(line);
            } catch (LibraryException e) {
                System.out.println("ERROR " + e.getMessage());
            }
        }
    }

    private static void execute(String line) throws LibraryException {
        String[] p = line.split("\\|", -1);
        switch (p[0]) {
            case "ADD_BOOK":
                library.addItem(new Book(p[1], p[2], p[3]));
                System.out.println("OK");
                break;
            case "ADD_MAGAZINE":
                library.addItem(new Magazine(p[1], p[2], p[3]));
                System.out.println("OK");
                break;
            case "ADD_REFERENCE":
                library.addItem(new ReferenceBook(p[1], p[2], p[3]));
                System.out.println("OK");
                break;
            case "ADD_MEMBER":
                library.addMember(makeMember(p[1], p[2], p[3]));
                System.out.println("OK");
                break;
            case "BORROW":
                int due = library.borrow(p[1], p[2]);
                System.out.println("OK due on day " + due);
                break;
            case "RETURN":
                ReturnResult result = library.returnItem(p[1]);
                if (result.getIssuedLoan() == null) {
                    System.out.println("OK fine " + result.getFine());
                } else {
                    Loan issued = result.getIssuedLoan();
                    System.out.println("OK fine " + result.getFine() + ", issued to "
                            + issued.getMember().getId() + " due on day " + issued.getDueDay());
                }
                break;
            case "RESERVE":
                library.reserve(p[1], p[2]);
                System.out.println("OK reserved");
                break;
            case "ADVANCE":
                int day = library.advance(Integer.parseInt(p[1]));
                System.out.println("OK today is day " + day);
                break;
            case "SEARCH":
                printSearch(library.search(p[1]));
                break;
            case "LOANS":
                printLoans(library.loansOf(p[1]));
                break;
            case "OVERDUE":
                printOverdue(library.overdueLoans());
                break;
            case "INVENTORY":
                printInventory();
                break;
            default:
                break;
        }
    }

    private static Member makeMember(String id, String name, String type) {
        switch (type) {
            case "STUDENT": return new Student(id, name);
            case "STAFF":   return new Staff(id, name);
            default:        return new Faculty(id, name); // FACULTY
        }
    }

    private static void printSearch(List<LibraryItem> found) {
        if (found.isEmpty()) {
            System.out.println("NONE");
            return;
        }
        for (LibraryItem item : found) {
            System.out.println(item.getId() + "|" + item.getTypeName() + "|" + item.getTitle());
        }
    }

    private static void printLoans(List<Loan> memberLoans) {
        if (memberLoans.isEmpty()) {
            System.out.println("NONE");
            return;
        }
        for (Loan loan : memberLoans) {
            System.out.println(loan.getItem().getId() + "|" + loan.getItem().getTitle()
                    + "|" + loan.getDueDay());
        }
    }

    private static void printOverdue(List<Loan> overdue) {
        if (overdue.isEmpty()) {
            System.out.println("NONE");
            return;
        }
        int today = library.getToday();
        for (Loan loan : overdue) {
            System.out.println(loan.getItem().getId() + "|" + loan.getMember().getId()
                    + "|" + loan.daysLate(today) + "|" + loan.fine(today));
        }
    }

    private static void printInventory() {
        if (library.inventory().isEmpty()) {
            System.out.println("NONE");
            return;
        }
        for (LibraryItem item : library.inventory()) {
            String status;
            if (!(item instanceof Borrowable)) {
                status = "NOT_BORROWABLE";
            } else {
                Loan loan = library.findLoan(item.getId());
                status = (loan == null) ? "AVAILABLE" : "ON_LOAN|" + loan.getMember().getId();
            }
            System.out.println(item.getId() + "|" + item.getTypeName() + "|" + status);
        }
    }
}