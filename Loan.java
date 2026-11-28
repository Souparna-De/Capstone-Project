// Step 9: one member holding one item. Fines come in step 10.
public class Loan {
    private final Borrowable item;
    private final Member member;
    private final int borrowDay;
    private final int dueDay;

    public Loan(Borrowable item, Member member, int borrowDay) {
        this.item = item;
        this.member = member;
        this.borrowDay = borrowDay;
        this.dueDay = borrowDay + member.getLoanPeriod();
    }

    public Borrowable getItem() { return item; }
    public Member getMember() { return member; }
    public int getBorrowDay() { return borrowDay; }
    public int getDueDay() { return dueDay; }
}