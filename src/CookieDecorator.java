public abstract class CookieDecorator implements Cookie {
    private Cookie cookie;

    public CookieDecorator(Cookie cookie) {
        this.cookie = cookie;
    }

    public Cookie getCookie() {
        return cookie;
    }

    public abstract String getExtraName();
    public abstract double getExtraPrice();

    @Override
    public String getDescription() {
        return cookie.getDescription() + ", " + getExtraName();
    }

    @Override
    public double getPrice() {
        return cookie.getPrice() + getExtraPrice();
    }
}