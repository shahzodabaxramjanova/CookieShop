public class Sprinkles extends CookieDecorator {

    public Sprinkles(Cookie cookie) {
        super(cookie);
    }

    @Override
    public String getExtraName() {
        return "Sprinkles";
    }

    @Override
    public double getExtraPrice() {
        return 0.50;
    }

    @Override
    public CookieDecorator wrap(Cookie cookie) {
        return new Sprinkles(cookie);
    }
}