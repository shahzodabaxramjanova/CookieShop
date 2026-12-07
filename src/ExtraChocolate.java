public class ExtraChocolate extends CookieDecorator {

    public ExtraChocolate(Cookie cookie) {
        super(cookie);
    }

    @Override
    public String getDescription() {
        return cookie.getDescription() + ", Extra Chocolate";
    }

    @Override
    public double getPrice() {
        return cookie.getPrice() + 0.70;
    }
}