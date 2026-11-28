public enum ItemType {
    MONEY("Деньги"),
    RING("Кольцо"), 
    BROOCH("Брошь"),
    FORK("Вилка"),
    SPOON("Ложка");

    private String name;
    ItemType(String name) {
        this.name = name;
    }
    public String getName() {
        return this.name;
    }
}