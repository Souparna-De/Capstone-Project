// The outcome of a return: the fine owed, and the new loan if a waiting member got the item.
public class ReturnResult {
    private final int fine;
    private final Loan issuedLoan;

    public ReturnResult(int fine, Loan issuedLoan) {
        this.fine = fine;
        this.issuedLoan = issuedLoan;
    }

    public int getFine() { return fine; }

    // The loan created for the next member in the queue, or null if nobody was waiting.
    public Loan getIssuedLoan() { return issuedLoan; }
}