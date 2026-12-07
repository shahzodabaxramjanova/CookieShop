public class ExtraChocolate extends CookieDecorator {

    public ExtraChocolate(Cookie cookie) {
        super(cookie);
    }

    @Override
    public String getExtraName() {
        return "Extra Chocolate";
    }

    @Override
    public double getExtraPrice() {
        return 0.70;
    }

    @Override
    public CookieDecorator wrap(Cookie cookie) {
        return new ExtraChocolate(cookie);
    }
}