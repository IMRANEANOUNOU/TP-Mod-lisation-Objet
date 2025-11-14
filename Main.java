import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {

        System.out.println("=== Testing Value Objects: Isbn & Email ===");
        Isbn isbn1 = new Isbn("978-3-16-148410-0");
        Isbn isbn2 = new Isbn("978-3-16-148410-0");
        Isbn isbn3 = new Isbn("978-1-23-456789-0");

        System.out.println(isbn1); // toString()
        System.out.println("isbn1 equals isbn2: " + isbn1.equals(isbn2)); // true
        System.out.println("isbn1 equals isbn3: " + isbn1.equals(isbn3)); // false
        System.out.println("isbn1 hashCode == isbn2 hashCode: " + (isbn1.hashCode() == isbn2.hashCode()));

        Email email1 = new Email("alice@example.com");
        Email email2 = new Email("alice@example.com");
        Email email3 = new Email("bob@example.com");

        System.out.println(email1);
        System.out.println("email1 equals email2: " + email1.equals(email2)); // true
        System.out.println("email1 equals email3: " + email1.equals(email3)); // false
        System.out.println("email1 hashCode == email2 hashCode: " + (email1.hashCode() == email2.hashCode()));

        System.out.println("\n=== Testing Book ===");
        Book book1 = new Book(isbn1, "Java Basics", "Alice", 2025);
        Book book2 = new Book(isbn2, "Java Basics", "Alice", 2025);
        Book book3 = new Book(isbn3, "Advanced Java", "Bob", 2023);

        System.out.println(book1);
        System.out.println("book1 equals book2: " + book1.equals(book2)); // true
        System.out.println("book1 equals book3: " + book1.equals(book3)); // false
        System.out.println("book1 hashCode == book2 hashCode: " + (book1.hashCode() == book2.hashCode()));

        System.out.println("\n=== Testing Member ===");
        Member m1 = new Member(1, "Alice", email1, LocalDate.now());
        Member m2 = new Member(1, "Alice", email2, LocalDate.now());
        Member m3 = new Member(2, "Bob", email3, LocalDate.now());

        System.out.println(m1);
        System.out.println("m1 equals m2: " + m1.equals(m2)); // true
        System.out.println("m1 equals m3: " + m1.equals(m3)); // false
        System.out.println("m1 hashCode == m2 hashCode: " + (m1.hashCode() == m2.hashCode()));

        System.out.println("\n=== Testing Loan & LoanStatus ===");
        Loan loan1 = new Loan(book1, m1, LocalDate.now().minusDays(10), LocalDate.now().plusDays(5), LoanStatus.ONGOING);
        Loan loan2 = new Loan(book1, m1, loan1.getLoanDate(), loan1.getDueDate(), loan1.getStatus());
        Loan loan3 = new Loan(book3, m3, LocalDate.now().minusDays(20), LocalDate.now().minusDays(5), LoanStatus.LATE);

        System.out.println(loan1);
        System.out.println("loan1 equals loan2: " + loan1.equals(loan2)); // true
        System.out.println("loan1 equals loan3: " + loan1.equals(loan3)); // false
        System.out.println("loan1 hashCode == loan2 hashCode: " + (loan1.hashCode() == loan2.hashCode()));

        System.out.println("loan1 enRetard: " + loan1.enRetard()); // false
        System.out.println("loan3 enRetard: " + loan3.enRetard()); // true

        System.out.println("\n=== Testing Library ===");
        Library lib = new Library(10, 10, 10);

        lib.addBook(book1);
        lib.addBook(book3);

        lib.registerMember(m1);
        lib.registerMember(m3);

        lib.loanBook(loan1);
        lib.loanBook(loan3);

        System.out.println("\nBooks in library:");
        for (Book b : lib.getBooks()) {
            System.out.println(b);
        }

        System.out.println("\nMembers in library:");
        for (Member m : lib.getMembers()) {
            System.out.println(m);
        }

        System.out.println("\nCurrent loans in library:");
        for (Loan l : lib.getCurrentLoans()) {
            System.out.println(l);
        }

    }
}
