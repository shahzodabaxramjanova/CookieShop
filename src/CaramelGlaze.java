public class CaramelGlaze extends Glaze {

    public CaramelGlaze(Cookie cookie) {
        super(cookie);
    }

    @Override
    public String getExtraName() {
        return "Caramel Glaze";
    }

    @Override
    public double getExtraPrice() {
        return 1.00;
    }

    @Override
    public CookieDecorator wrap(Cookie cookie) {
        return new CaramelGlaze(cookie);
    }
}