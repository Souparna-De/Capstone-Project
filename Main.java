import java.util.Scanner;

// Step 10: adds ADVANCE to the command loop.
public class Main {
    private static final Library library = new Library();

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        while (in.hasNextLine()) {
            String line = in.nextLine().trim();
            if (line.isEmpty()) continue;
            execute(line);
        }
    }

    private static void execute(String line) {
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
                System.out.println(library.borrow(p[1], p[2]));
                break;
            case "RETURN":
                System.out.println(library.returnItem(p[1]));
                break;
            case "ADVANCE":
                System.out.println(library.advance(Integer.parseInt(p[1])));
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