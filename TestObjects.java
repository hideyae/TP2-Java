public class TestObjects {

    public static void main(String[] args) {
        // ----- Objets-valeur -----
        Isbn isbn1 = new Isbn("0000000000");
        Isbn isbn2 = new Isbn("0000000000");

        Email email1 = new Email("test@example.com");
        Email email2 = new Email("test@example.com");

        // equals
        System.out.println("Isbn equals: " + isbn1.equals(isbn2)); // true
        System.out.println("Email equals: " + email1.equals(email2)); // true

        // hashCode
        System.out.println("Isbn hashCode equal: " + (isbn1.hashCode() == isbn2.hashCode())); // true
        System.out.println("Email hashCode equal: " + (email1.hashCode() == email2.hashCode())); // true

        // toString
        System.out.println("Isbn toString: " + isbn1);
        System.out.println("Email toString: " + email1);

        // ----- Book -----
        Book book1 = new Book(isbn1, "Title", "Author", 2025);
        Book book2 = new Book(isbn2, "Title", "Author", 2025);

        System.out.println("Book equals: " + book1.equals(book2)); // true
        System.out.println("Book hashCode: " + book1.hashCode());
        System.out.println("Book toString: " + book1);

        // ----- Member -----
        String registrationDate = "2025-11-13"; // use String instead of LocalDate
        Member member1 = new Member("ID1", "Full Name", email1, registrationDate);
        Member member2 = new Member("ID1", "Full Name", email2, registrationDate);

        System.out.println("Member equals: " + member1.equals(member2)); // true
        System.out.println("Member hashCode: " + member1.hashCode());
        System.out.println("Member toString: " + member1);

        // ----- Loan -----
        String loanDate = "2025-11-13";
        String dueDate = "2025-11-27"; // 14 days later
        Loan loan1 = new Loan(book1, member1, loanDate, dueDate);
        Loan loan2 = new Loan(book2, member2, loanDate, dueDate);

        System.out.println("Loan equals: " + loan1.equals(loan2)); // true
        System.out.println("Loan hashCode: " + loan1.hashCode());
        System.out.println("Loan toString: " + loan1);
    }
}
