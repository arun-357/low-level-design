import java.util.ArrayList;
import java.util.List;

public class Member {
    private String id;
    private String name;
    private List<Loan> loans;

    public Member(String id, String name) {
        this.id = id;
        this.name = name;
        this.loans = new ArrayList<>();
    }

    public void addLoan(Loan loan) {
        loans.add(loan);
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public List<Loan> getLoans() {
        return loans;
    }
}
