import java.time.LocalDate;
import java.util.Objects;

public class Loan {
    private final String loanId;
    private final Book book;
    private final Member member;
    private final LocalDate borrowDate;
    private final LocalDate dueDate;
    private LocalDate returnDate;
    private LoanStatus status;
    
    public Loan(String loanId, Book book, Member member, LocalDate borrowDate, int loanDurationDays) {
        this.loanId = validateLoanId(loanId);
        this.book = Objects.requireNonNull(book, "Book cannot be null");
        this.member = Objects.requireNonNull(member, "Member cannot be null");
        this.borrowDate = Objects.requireNonNull(borrowDate, "Borrow date cannot be null");
        this.dueDate = borrowDate.plusDays(loanDurationDays);
        this.status = LoanStatus.ACTIVE;
    }
    
    private String validateLoanId(String loanId) {
        if (loanId == null || loanId.trim().isEmpty()) {
            throw new IllegalArgumentException("Loan ID cannot be null or empty");
        }
        return loanId.trim();
    }
    
    // Méthodes de gestion
    public void returnBook(LocalDate returnDate) {
        if (returnDate.isBefore(borrowDate)) {
            throw new IllegalArgumentException("Return date cannot be before borrow date");
        }
        this.returnDate = returnDate;
        this.status = returnDate.isAfter(dueDate) ? LoanStatus.OVERDUE : LoanStatus.RETURNED;
    }
    
    // Getters
    public String getLoanId() { return loanId; }
    public Book getBook() { return book; }
    public Member getMember() { return member; }
    public LocalDate getBorrowDate() { return borrowDate; }
    public LocalDate getDueDate() { return dueDate; }
    public LocalDate getReturnDate() { return returnDate; }
    public LoanStatus getStatus() { return status; }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Loan loan)) return false;
        return Objects.equals(loanId, loan.loanId);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(loanId);
    }
    
    @Override
    public String toString() {
        return String.format("Loan[id=%s, book=%s, member=%s, status=%s]", 
                           loanId, book.getTitle(), member.getFullName(), status);
    }
}