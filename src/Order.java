import java.util.ArrayList;

public class Order {
    private Cookie cookie;
    private ArrayList<OrderObserver> observers = new ArrayList<>();

    public Order(Cookie cookie) {
        this.cookie = cookie;
    }

    public Cookie getCookie() {
        return cookie;
    }

    public double getTotal() {
        return cookie.getPrice();
    }

    public void addObserver(OrderObserver observer) {
        observers.add(observer);
    }

    private void notifyObservers(String message) {
        for (OrderObserver observer : observers) {
            observer.update(message, cookie);
        }
    }

    private String getSummary() {
        return String.format("%s. Price: $%.2f", cookie.getDescription().replace(", ", " + "), getTotal());
    }

    public void start() {
        notifyObservers("Wow. You picked " + getSummary() + ". Now let's add something tasty.");
    }

    public void addTopping(CookieDecorator topping) {
        if (topping instanceof Glaze && hasGlaze()) {
            cookie = topping.wrap(withoutGlaze());
            notifyObservers("Glaze swapped. Your cookie: " + getSummary() + ".");
            return;
        }
        cookie = topping;
        notifyObservers("Yummy choice. Your cookie: " + getSummary() + ".");
    }

    private Cookie withoutGlaze() {
        ArrayList<CookieDecorator> kept = new ArrayList<>();
        Cookie current = cookie;
        while (current instanceof CookieDecorator) {
            CookieDecorator layer = (CookieDecorator) current;
            if (!(layer instanceof Glaze)) {
                kept.add(0, layer);
            }
            current = layer.getCookie();
        }
        for (CookieDecorator layer : kept) {
            current = layer.wrap(current);
        }
        return current;
    }

    public boolean hasGlaze() {
        Cookie current = cookie;
        while (current instanceof CookieDecorator) {
            if (current instanceof Glaze) {
                return true;
            }
            current = ((CookieDecorator) current).getCookie();
        }
        return false;
    }

    public void undo() {
        if (cookie instanceof CookieDecorator) {
            cookie = ((CookieDecorator) cookie).getCookie();
            notifyObservers("Done. The last extra was removed. Your cookie: " + getSummary() + ".");
        } else {
            notifyObservers("Your cookie has no extras yet. Try adding a topping first.");
        }
    }

    public void printReceipt(String customerName) {
        ArrayList<String> extras = new ArrayList<>();
        Cookie current = cookie;
        while (current instanceof CookieDecorator) {
            CookieDecorator extra = (CookieDecorator) current;
            extras.add(0, String.format("  + %-28s%8s",
                    extra.getExtraName(), String.format("$%.2f", extra.getExtraPrice())));
            current = extra.getCookie();
        }
        
        System.out.println("          COOKIE SHOP RECEIPT");
        System.out.println("========================================");
        System.out.println("Customer: " + customerName);
        System.out.println("----------------------------------------");
        System.out.printf("%-32s%8s%n", current.getDescription(), String.format("$%.2f", current.getPrice()));
        for (String extra : extras) {
            System.out.println(extra);
        }
        System.out.println("----------------------------------------");
        System.out.printf("%-32s%8s%n", "TOTAL:", String.format("$%.2f", getTotal()));
        System.out.println("========================================");
    }

    public void place() {
        notifyObservers("Yay. Your order is accepted. Your cookie: " + getSummary() + ". It'll be ready soon.");
    }

    public void cancel() {
        notifyObservers("Oops. Your order is cancelled. We'll wait for you next time. Bye.");
    }
}