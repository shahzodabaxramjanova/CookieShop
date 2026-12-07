public class Sprinkles extends CookieDecorator {
    public static final double PRICE = 0.50;

    public Sprinkles(Cookie cookie) {
        super(cookie);
    }

    @Override
    public String getExtraName() {
        return "Sprinkles";
    }

    @Override
    public double getExtraPrice() {
        return PRICE;
    }

    @Override
    public CookieDecorator wrap(Cookie cookie) {
        return new Sprinkles(cookie);
    }
}