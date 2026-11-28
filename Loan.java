//Step 10: One member holding one item. Knows its own lateness and fine.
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

    // No fine if returned on or before the due day.
    public int daysLate(int today) {
        return Math.max(0, today - dueDay);
    }

    public int fine(int today) {
        return daysLate(today) * item.getFinePerDay();
    }
}