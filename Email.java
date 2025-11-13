public record Email(String address) {
    public Email {
        if (address == null || !address.matches("^[A-Za-z0-9+_.-]+@(.+)$")) {
            throw new IllegalArgumentException("Invalid email format");
        }
    }
    
    @Override
    public String toString() {
        return address;
    }
}