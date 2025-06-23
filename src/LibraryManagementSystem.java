import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class LibraryManagementSystem {
    private List<Member> members = new ArrayList<>();
    private List<Loan> loans = new ArrayList<>();
    private Catalog catalog = new Catalog();
    private int loanId = 1;

    public void registerMember(Member member) {
        members.add(member);
    }

    public void addBook(Book book) {
        catalog.addBooks(book);
    }

    public List<Book> searchBooks(String title) {
        return catalog.searchByTitle(title);
    }

    public Loan borrowBook(Member member, Book book) {
        List<BookCopy> isAvailable = book.getAvailableCopies();
        if (isAvailable.isEmpty()) {
            System.out.println("Not Available!");
            return null;
        }

        BookCopy copy = isAvailable.get(0);
        copy.markBorrowed();
        Loan loan = new Loan(loanId++, member, copy, new Date());
        loans.add(loan);
        member.addLoan(loan);
        return loan;
    }

    public void returnBook(Member member, BookCopy copy) {
        for (Loan loan : loans) {
            if (loan.getReturnedDate() == null && loan.getBookCopy().equals(copy)) {
                loan.markReturned(new Date());
                return;
            }
        }
    }

    public List<Loan> getLoans() {
        return loans;
    }
}
