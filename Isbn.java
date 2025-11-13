public record Isbn(String value) {
    public Isbn {
        if (value == null || !value.matches("\\d{13}")) {
            throw new IllegalArgumentException("ISBN must be 13 digits");
        }
    }
    
    @Override
    public String toString() {
        return value;
    }
}
