import java.time.LocalDateTime;
import java.util.Date;

public class Loan {
    private int id;
    private Member member;
    private BookCopy bookCopy;
    private Date loanDate;
    private Date returnedDate;

    public Loan(int id, Member member, BookCopy bookCopy, Date loanDate) {
        this.id = id;
        this.member = member;
        this.bookCopy = bookCopy;
        this.loanDate = loanDate;
    }

    public void markReturned(Date returnedDate) {
        this.returnedDate = returnedDate;
        bookCopy.markReturned();
    }

    public Date getReturnedDate() {
        return returnedDate;
    }

    public BookCopy getBookCopy() {
        return bookCopy;
    }
}
