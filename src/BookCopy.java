public class BookCopy {
    private int copyId;
    private Book book;
    private boolean isAvailable;

    public BookCopy(int copyId, Book book) {
        this.copyId = copyId;
        this.book = book;
        this.isAvailable = true;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public int getCopyId() {
        return copyId;
    }

    public void markBorrowed() {
        this.isAvailable = false;
    }

    public void markReturned() {
        this.isAvailable = true;
    }

    public Book getBook() {
        return book;
    }
}
