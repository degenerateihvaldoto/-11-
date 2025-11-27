package zadacha_11;

public class FootballPlayer {
    private final String name;
    private final int price;

    public FootballPlayer(String name, int price) {
        this.name = name;
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public int getPrice() {
        return price;
    }

    @Override
    public String toString() {
        return "FootballPlayer{" +
                "name='" + name + '\'' +
                ", price=" + price +
                '}';
    }
}