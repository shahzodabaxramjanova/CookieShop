public abstract class CookieDecorator implements Cookie {
    protected Cookie cookie;

    public CookieDecorator(Cookie cookie) {
        this.cookie = cookie;
    }

    public Cookie getCookie() {
        return cookie;
    }
}