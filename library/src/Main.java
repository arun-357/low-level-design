import java.util.List;

public class Main {
    public static void main(String[] args) {

        Book GOT = new Book("Game of Thrones", "Arun", "2456789");
        BookCopy GOTCopy1 = new BookCopy(1, GOT);
        BookCopy GOTCopy2 = new BookCopy(2, GOT);
        GOT.addCopies(GOTCopy1);
        GOT.addCopies(GOTCopy2);

        Member arun = new Member("1", "Arun");
        Member harish = new Member("1", "Harish");

        LibraryManagementSystem service = new LibraryManagementSystem();
        service.addBook(GOT);
        service.registerMember(arun);
        service.registerMember(harish);

        List<Book> foundBooks = service.searchBooks("Game of thrones");
        for (Book b : foundBooks) {
            System.out.println("- " + b.getTitle() + " by " + b.getAuthor());
        }

        Loan loan1 = service.borrowBook(arun, GOT);
        System.out.println("Arun borrowed copy: " + loan1.getBookCopy().getCopyId());

        Loan loan2 = service.borrowBook(arun, GOT);
        System.out.println("Arun borrowed copy: " + loan2.getBookCopy().getCopyId());

        Loan loan3 = service.borrowBook(harish, GOT);
        if (loan3 == null) System.out.println("Nope!");
        else System.out.println("Harish borrowed copy: " + loan3.getBookCopy().getCopyId());

        service.returnBook(arun, loan1.getBookCopy());
        System.out.println("Arun returned his book.");
    }
}