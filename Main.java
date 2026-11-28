public class Main {
    public static void main(String[] args) {
        Book book = new Book("B1", "Introduction to Algorithms", "Cormen");
        Magazine magazine = new Magazine("M1", "Resonance", "Oct 2026");
        ReferenceBook ref = new ReferenceBook("R1", "Mahabharata", "Vyasa");

        Member student = new Student("S1", "Ananya Rao");
        Member staff = new Staff("T1", "Ravi Kumar");
        Member faculty = new Faculty("F1", "Meera Iyer");

        System.out.println("Book fine per day: " + book.getFinePerDay());
        System.out.println("Magazine fine per day: " + magazine.getFinePerDay());
        System.out.println(ref.getTypeName() + " is not borrowable");

        System.out.println("Student: max " + student.getMaxItems() + ", period " + student.getLoanPeriod());
        System.out.println("Staff: max " + staff.getMaxItems() + ", period " + staff.getLoanPeriod());
        System.out.println("Faculty: max " + faculty.getMaxItems() + ", period " + faculty.getLoanPeriod());
    }
}