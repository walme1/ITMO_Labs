public record Traits(int courage) {
    public Traits {
        if (courage < 0 || courage > 100) {
            throw new IllegalArgumentException("Смелость должна быть от 0 до 100");
        }
    }
}