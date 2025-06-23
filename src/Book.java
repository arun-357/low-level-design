import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Book {
    private String title;
    private String author;
    private String isbn;
    private List<BookCopy> copies;

    public Book(String title, String author, String isbn) {
        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.copies = new ArrayList<>();
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public String getIsbn() {
        return isbn;
    }

    public List<BookCopy> getAvailableCopies() {
        return copies.stream().filter(BookCopy::isAvailable).collect(Collectors.toList());
    }

    public void addCopies(BookCopy copy) {
        copies.add(copy);
    }
}
