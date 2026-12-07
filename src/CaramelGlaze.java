public class CaramelGlaze extends Glaze {

    public CaramelGlaze(Cookie cookie) {
        super(cookie);
    }

    @Override
    public String getDescription() {
        return cookie.getDescription() + ", Caramel Glaze";
    }

    @Override
    public double getPrice() {
        return cookie.getPrice() + 1.00;
    }
}