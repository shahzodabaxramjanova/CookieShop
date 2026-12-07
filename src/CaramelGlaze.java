public class CaramelGlaze extends Glaze {
    public static final double PRICE = 1.00;

    public CaramelGlaze(Cookie cookie) {
        super(cookie);
    }

    @Override
    public String getExtraName() {
        return "Caramel Glaze";
    }

    @Override
    public double getExtraPrice() {
        return PRICE;
    }

    @Override
    public CookieDecorator wrap(Cookie cookie) {
        return new CaramelGlaze(cookie);
    }
}