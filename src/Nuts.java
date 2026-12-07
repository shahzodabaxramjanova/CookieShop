public class Nuts extends CookieDecorator {

    public Nuts(Cookie cookie) {
        super(cookie);
    }

    @Override
    public String getDescription() {
        return cookie.getDescription() + ", Nuts";
    }

    @Override
    public double getPrice() {
        return cookie.getPrice() + 0.80;
    }
}