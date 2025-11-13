import java.util.Objects;

public class Book {
    private final Isbn isbn;
    private final String title;
    private final String author;
    private final int publicationYear;
    
    public Book(Isbn isbn, String title, String author, int publicationYear) {
        this.isbn = Objects.requireNonNull(isbn, "ISBN cannot be null");
        this.title = validateTitle(title);
        this.author = validateAuthor(author);
        this.publicationYear = validatePublicationYear(publicationYear);
    }
    
    private String validateTitle(String title) {
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Title cannot be null or empty");
        }
        return title.trim();
    }
    
    private String validateAuthor(String author) {
        if (author == null || author.trim().isEmpty()) {
            throw new IllegalArgumentException("Author cannot be null or empty");
        }
        return author.trim();
    }
    
    private int validatePublicationYear(int year) {
        if (year < 1450 || year > java.time.Year.now().getValue()) {
            throw new IllegalArgumentException("Invalid publication year");
        }
        return year;
    }
    
    // Getters
    public Isbn getIsbn() { return isbn; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public int getPublicationYear() { return publicationYear; }
    
    // equals/hashCode/toString
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Book book)) return false;
        return Objects.equals(isbn, book.isbn);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(isbn);
    }
    
    @Override
    public String toString() {
        return String.format("Book[isbn=%s, title=%s, author=%s, year=%d]", 
                           isbn, title, author, publicationYear);
    }
}