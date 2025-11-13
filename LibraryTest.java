
import java.time.LocalDate;
import java.util.Set;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class LibraryTest {
    
    @Test
    void testValueObjectsEqualsHashCode() {
        // Test ISBN
        Isbn isbn1 = new Isbn("9781234567897");
        Isbn isbn2 = new Isbn("9781234567897");
        Isbn isbn3 = new Isbn("9789876543210");
        
        assertEquals(isbn1, isbn2);
        assertNotEquals(isbn1, isbn3);
        assertEquals(isbn1.hashCode(), isbn2.hashCode());
        
        // Test Email
        Email email1 = new Email("test@email.com");
        Email email2 = new Email("test@email.com");
        Email email3 = new Email("other@email.com");
        
        assertEquals(email1, email2);
        assertNotEquals(email1, email3);
        assertEquals(email1.hashCode(), email2.hashCode());
    }
    
    @Test
    void testBookEqualsHashCodeToString() {
        Isbn isbn = new Isbn("9781234567897");
        Book book1 = new Book(isbn, "Effective Java", "Joshua Bloch", 2018);
        Book book2 = new Book(isbn, "Effective Java", "Joshua Bloch", 2018);
        Book book3 = new Book(new Isbn("9789876543210"), "Another Book", "Author", 2020);
        
        // Test equals/hashCode basé sur ISBN
        assertEquals(book1, book2);
        assertNotEquals(book1, book3);
        assertEquals(book1.hashCode(), book2.hashCode());
        
        // Test toString contient les informations minimales
        String toString = book1.toString();
        assertTrue(toString.contains("Effective Java"));
        assertTrue(toString.contains("Joshua Bloch"));
        assertTrue(toString.contains("2018"));
    }
    
    @Test
    void testMemberEqualsHashCodeToString() {
        Email email = new Email("alice@email.com");
        Member member1 = new Member("M001", "Alice Dupont", email, LocalDate.now());
        Member member2 = new Member("M001", "Alice Dupont", email, LocalDate.now());
        Member member3 = new Member("M002", "Bob Martin", new Email("bob@email.com"), LocalDate.now());
        
        // Test equals/hashCode basé sur ID
        assertEquals(member1, member2);
        assertNotEquals(member1, member3);
        assertEquals(member1.hashCode(), member2.hashCode());
        
        // Test toString
        String toString = member1.toString();
        assertTrue(toString.contains("Alice Dupont"));
        assertTrue(toString.contains("M001"));
    }
    
    @Test
    void testLoanStatusTransitions() {
        // Test transitions valides
        assertTrue(LoanStatus.ONGOING.canTransitionTo(LoanStatus.RETURNED));
        assertTrue(LoanStatus.ONGOING.canTransitionTo(LoanStatus.LATE));
        assertTrue(LoanStatus.LATE.canTransitionTo(LoanStatus.RETURNED));
        
        // Test transitions invalides
        assertFalse(LoanStatus.RETURNED.canTransitionTo(LoanStatus.ONGOING));
        assertFalse(LoanStatus.LATE.canTransitionTo(LoanStatus.ONGOING));
        
        // Test statuts actifs
        assertTrue(LoanStatus.ONGOING.isActive());
        assertTrue(LoanStatus.LATE.isActive());
        assertFalse(LoanStatus.RETURNED.isActive());
    }
    
    @Test
    void testLibraryEncapsulation() {
        Library library = new Library("Test Library");
        Book book = new Book(new Isbn("9781234567897"), "Title", "Author", 2020);
        
        library.addBook(book);
        
        // Test que la collection retournée est non modifiable
        Set<Book> books = library.getBooks();
        assertThrows(UnsupportedOperationException.class, () -> books.add(book));
        
        // Test que la collection interne n'est pas exposée
        assertEquals(1, library.getBookCount());
    }
    
    @Test
    void testCompleteLoanScenario() {
        Library library = new Library("Municipal Library");
        
        // Création des objets
        Book book = new Book(new Isbn("9781234567897"), "Java Programming", "James Gosling", 2020);
        Member member = new Member("M001", "Alice", new Email("alice@email.com"), LocalDate.now());
        
        // Ajout à la bibliothèque
        library.addBook(book);
        library.registerMember(member);
        
        // Emprunt
        Loan loan = library.loanBook(book, member, 14);
        assertEquals(LoanStatus.ONGOING, loan.getStatus());
        assertEquals(1, library.getActiveLoanCount());
        
        // Retour
        library.returnBook(loan, LocalDate.now().plusDays(10));
        assertEquals(LoanStatus.RETURNED, loan.getStatus());
        assertEquals(0, library.getActiveLoanCount());
    }
    
    // Tests supplémentaires pour couvrir les cas d'erreur
    @Test
    void testInvalidIsbn() {
        assertThrows(IllegalArgumentException.class, () -> new Isbn("123")); // Trop court
        assertThrows(IllegalArgumentException.class, () -> new Isbn("abcdefghijklm")); // Pas des chiffres
    }
    
    @Test
    void testInvalidEmail() {
        assertThrows(IllegalArgumentException.class, () -> new Email("invalid-email"));
        assertThrows(IllegalArgumentException.class, () -> new Email("test@"));
    }
    
    @Test
    void testDuplicateBook() {
        Library library = new Library("Test Library");
        Book book = new Book(new Isbn("9781234567897"), "Title", "Author", 2020);
        
        library.addBook(book);
        assertThrows(IllegalArgumentException.class, () -> library.addBook(book));
    }
    
    @Test
    void testLoanNonExistentBook() {
        Library library = new Library("Test Library");
        Book book = new Book(new Isbn("9781234567897"), "Title", "Author", 2020);
        Member member = new Member("M001", "Alice", new Email("alice@email.com"), LocalDate.now());
        
        library.registerMember(member);
        assertThrows(IllegalArgumentException.class, () -> library.loanBook(book, member, 14));
    }
}