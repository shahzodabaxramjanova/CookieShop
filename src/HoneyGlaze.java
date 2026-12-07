public class HoneyGlaze extends Glaze {

    public HoneyGlaze(Cookie cookie) {
        super(cookie);
    }

    @Override
    public String getDescription() {
        return cookie.getDescription() + ", Honey Glaze";
    }

    @Override
    public double getPrice() {
        return cookie.getPrice() + 0.90;
    }
}