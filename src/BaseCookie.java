public abstract class BaseCookie implements Cookie {
    private String name;
    private double price;

    public BaseCookie(String name, double price) {
        this.name = name;
        this.price = price;
    }

    @Override
    public String getDescription() {
        return name;
    }

    @Override
    public double getPrice() {
        return price;
    }
}