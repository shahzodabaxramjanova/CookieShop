public class HoneyGlaze extends Glaze {

    public HoneyGlaze(Cookie cookie) {
        super(cookie);
    }

    @Override
    public String getExtraName() {
        return "Honey Glaze";
    }

    @Override
    public double getExtraPrice() {
        return 0.90;
    }

    @Override
    public CookieDecorator wrap(Cookie cookie) {
        return new HoneyGlaze(cookie);
    }
}