public class Nuts extends CookieDecorator {

    public Nuts(Cookie cookie) {
        super(cookie);
    }

    @Override
    public String getExtraName() {
        return "Nuts";
    }

    @Override
    public double getExtraPrice() {
        return 0.80;
    }

    @Override
    public CookieDecorator wrap(Cookie cookie) {
        return new Nuts(cookie);
    }
}