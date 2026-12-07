public class ExtraChocolate extends CookieDecorator {
    public static final double PRICE = 0.70;

    public ExtraChocolate(Cookie cookie) {
        super(cookie);
    }

    @Override
    public String getExtraName() {
        return "Extra Chocolate";
    }

    @Override
    public double getExtraPrice() {
        return PRICE;
    }

    @Override
    public CookieDecorator wrap(Cookie cookie) {
        return new ExtraChocolate(cookie);
    }
}