import java.time.LocalDate;
import java.util.Objects;

public class Member {
    private final String id;
    private final String fullName;
    private final Email email;
    private final LocalDate registrationDate;
    
    public Member(String id, String fullName, Email email, LocalDate registrationDate) {
        this.id = validateId(id);
        this.fullName = validateFullName(fullName);
        this.email = Objects.requireNonNull(email, "Email cannot be null");
        this.registrationDate = validateRegistrationDate(registrationDate);
    }
    
    private String validateId(String id) {
        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("ID cannot be null or empty");
        }
        return id.trim();
    }
    
    private String validateFullName(String fullName) {
        if (fullName == null || fullName.trim().isEmpty()) {
            throw new IllegalArgumentException("Full name cannot be null or empty");
        }
        return fullName.trim();
    }
    
    private LocalDate validateRegistrationDate(LocalDate date) {
        if (date == null || date.isAfter(LocalDate.now())) {
            throw new IllegalArgumentException("Registration date cannot be in the future");
        }
        return date;
    }
    
    // Getters
    public String getId() { return id; }
    public String getFullName() { return fullName; }
    public Email getEmail() { return email; }
    public LocalDate getRegistrationDate() { return registrationDate; }
    
    // equals/hashCode/toString
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Member member)) return false;
        return Objects.equals(id, member.id);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
    
    @Override
    public String toString() {
        return String.format("Member[id=%s, name=%s, email=%s, registered=%s]", 
                           id, fullName, email, registrationDate);
    }
}