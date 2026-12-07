public class HoneyGlaze extends Glaze {
    public static final double PRICE = 0.90;

    public HoneyGlaze(Cookie cookie) {
        super(cookie);
    }

    @Override
    public String getExtraName() {
        return "Honey Glaze";
    }

    @Override
    public double getExtraPrice() {
        return PRICE;
    }

    @Override
    public CookieDecorator wrap(Cookie cookie) {
        return new HoneyGlaze(cookie);
    }
}