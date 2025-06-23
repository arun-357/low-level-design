import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Catalog {
    private List<Book> books = new ArrayList<>();

    public void addBooks(Book book) {
        books.add(book);
    }

    public List<Book> searchByTitle(String title) {
        return books.stream().filter(b -> b.getTitle().equalsIgnoreCase(title)).collect(Collectors.toList());
    }

    public List<Book> searchByAuthor(String author) {
        return books.stream()
                .filter(b -> b.getAuthor().equalsIgnoreCase(author))
                .toList();
    }

    public List<Book> searchByISBN(String isbn) {
        return books.stream()
                .filter(b -> b.getIsbn().equals(isbn))
                .toList();
    }
}
