import java.util.*;

public class Library {
    private final String name;
    private final Set<Book> books;
    private final Set<Member> members;
    private final Map<String, Loan> activeLoans;
    
    public Library(String name) {
        this.name = validateName(name);
        this.books = new HashSet<>();
        this.members = new HashSet<>();
        this.activeLoans = new HashMap<>();
    }
    
    private String validateName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Library name cannot be null or empty");
        }
        return name.trim();
    }
    
    // Gestion des livres
    public void addBook(Book book) {
        if (books.contains(book)) {
            throw new IllegalArgumentException("Book already exists in library");
        }
        books.add(book);
    }
    
    public void removeBook(Book book) {
        // Vérifier si le livre est actuellement emprunté
        boolean isBorrowed = activeLoans.values().stream()
            .anyMatch(loan -> loan.getBook().equals(book));
        
        if (isBorrowed) {
            throw new IllegalStateException("Cannot remove a book that is currently borrowed");
        }
        books.remove(book);
    }
    
    // Gestion des membres
    public void registerMember(Member member) {
        if (members.contains(member)) {
            throw new IllegalArgumentException("Member already registered");
        }
        members.add(member);
    }
    
    // Gestion des emprunts
    public Loan borrowBook(Book book, Member member, int loanDurationDays) {
        if (!books.contains(book)) {
            throw new IllegalArgumentException("Book not found in library");
        }
        if (!members.contains(member)) {
            throw new IllegalArgumentException("Member not registered");
        }
        
        // Vérifier si le livre est déjà emprunté
        boolean bookAlreadyBorrowed = activeLoans.values().stream()
            .anyMatch(loan -> loan.getBook().equals(book) && loan.getStatus() == LoanStatus.ACTIVE);
        
        if (bookAlreadyBorrowed) {
            throw new IllegalStateException("Book is already borrowed");
        }
        
        String loanId = generateLoanId(book, member);
        Loan loan = new Loan(loanId, book, member, java.time.LocalDate.now(), loanDurationDays);
        activeLoans.put(loanId, loan);
        
        return loan;
    }
    
    private String generateLoanId(Book book, Member member) {
        return book.getIsbn() + "_" + member.getId() + "_" + System.currentTimeMillis();
    }
    
    // Getters avec encapsulation (copies défensives)
    public Set<Book> getBooks() {
        return new HashSet<>(books);
    }
    
    public Set<Member> getMembers() {
        return new HashSet<>(members);
    }
    
    public Collection<Loan> getActiveLoans() {
        return new ArrayList<>(activeLoans.values());
    }
    
    @Override
    public String toString() {
        return String.format("Library[name=%s, books=%d, members=%d, activeLoans=%d]", 
                           name, books.size(), members.size(), activeLoans.size());
    }
}