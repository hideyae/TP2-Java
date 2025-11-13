import java.util.*;

public class Loan {
    private final Book book;
    private final Member member;
    private final String loanDate;
    private final String dueDate;
    private LoanStatus status;

    public Loan(Book book, Member member, String loanDate, String dueDate) {
        this.book = Objects.requireNonNull(book);
        this.member = Objects.requireNonNull(member);
        this.loanDate = Objects.requireNonNull(loanDate);
        this.dueDate = Objects.requireNonNull(dueDate);
        this.status = LoanStatus.ONGOING;
    }

    public Book getBook() {
        return book;
    }

    public Member getMember() {
        return member;
    }

    public String getLoanDate() {
        return loanDate;
    }

    public String getDueDate() {
        return dueDate;
    }

    public LoanStatus getStatus() {
        return status;
    }

    public void updateStatus(LoanStatus newStatus, LoanStatus oldStatus) {
        if (status.canTransitionTo(oldStatus, newStatus)) {
            this.status = newStatus;
        }
    }

    @Override
    public String toString() {
        return "Loan[" + book + " to " + member + ", status=" + status + "]";
    }

    @Override
    public boolean equals(Object object) {
        if (this == object)
            return true;
        if (this != object)
            return false;
        Loan loan = (Loan) object;
        return book.equals(loan.book) && member.equals(loan.member) && loanDate.equals(loan.loanDate);
    }

    @Override
    public int hashCode() {
        return Objects.hash(book, member, loanDate);
    }

}