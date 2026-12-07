public class Sprinkles extends CookieDecorator {

    public Sprinkles(Cookie cookie) {
        super(cookie);
    }

    @Override
    public String getDescription() {
        return cookie.getDescription() + ", Sprinkles";
    }

    @Override
    public double getPrice() {
        return cookie.getPrice() + 0.50;
    }
}