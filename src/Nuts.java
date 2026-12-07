public class Nuts extends CookieDecorator {
    public static final double PRICE = 0.80;

    public Nuts(Cookie cookie) {
        super(cookie);
    }

    @Override
    public String getExtraName() {
        return "Nuts";
    }

    @Override
    public double getExtraPrice() {
        return PRICE;
    }

    @Override
    public CookieDecorator wrap(Cookie cookie) {
        return new Nuts(cookie);
    }
}