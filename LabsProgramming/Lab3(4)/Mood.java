public enum Mood {
    CALM("Спокойный"),
    SCARED("Напуганный"),
    HAPPY("Радостный");

    private final String name;
    Mood(String name) {
        this.name = name;
    }
    public String getName() {
        return this.name;
    }
}
