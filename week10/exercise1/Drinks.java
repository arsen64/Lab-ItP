public enum Drinks {
    DOBRI_COLA("Dobri Cola", 2.5),
    DOBRI_LIME("Dobri Lime", 2.2),
    DOBRI_APELSIN("Dobri Apelsin", 3.0);

    private final String name;
    private final double price;

    Drinks(String name, double price) {
        this.name = name;
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }
}
