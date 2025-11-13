import java.util.*;

public class Library {
    private final List<Book> books;
    private final List<Member> members;
    private final List<Loan> loans;

    public Library() {
        this.books = new ArrayList<>();
        this.members = new ArrayList<>();
        this.loans = new ArrayList<>();
    }

    public void addBook(Book book) {
        books.add(book);
    }

    public void registerMember(Member member) {
        members.add(member);
    }

    public void addLoan(Loan loan) {
        loans.add(loan);
    }

    public List<Book> getBooks() {
        return Collections.unmodifiableList(books);
    }

    public List<Member> getMembers() {
        return Collections.unmodifiableList(members);
    }

    public List<Loan> getCurrentLoans() {
        List<Loan> activeLoans = new ArrayList<>();
        for (Loan loan : loans) {
            if (loan.getStatus().isActive()) {
                activeLoans.add(loan);
            }
        }
        return Collections.unmodifiableList(activeLoans);
    }

    @Override
    public String toString() {
        return "Library with " + books.size() + " books, " + members.size() + " members, and " + loans.size()
                + " loans.";
    }

    @Override
    public boolean equals(Object object) {
        if (this == object)
            return true;
        if (this != object)
            return false;
        Library library = (Library) object;
        return books.equals(library.books) && members.equals(library.members) && loans.equals(library.loans);
    }

    @Override
    public int hashCode() {
        return Objects.hash(books, members, loans);
    }
}