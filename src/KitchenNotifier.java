public class KitchenNotifier implements OrderObserver {

    @Override
    public void update(String message, Cookie cookie) {
        if (message.contains("picked")) {
            System.out.println("[Kitchen] Preparing the dough for a " + cookie.getDescription() + ".");
        } else if (message.contains("Yummy choice")) {
            System.out.println("[Kitchen] Adding " + getLastExtra(cookie) + ".");
        } else if (message.contains("already has a glaze")) {
            System.out.println("[Kitchen] No change. Keeping the " + getLastExtra(cookie) + ".");
        } else if (message.contains("removed")) {
            System.out.println("[Kitchen] Extra taken off. Now making: " + cookie.getDescription().replace(", ", " + ") + ".");
        } else if (message.contains("no extras yet")) {
            System.out.println("[Kitchen] Nothing to take off.");
        } else if (message.contains("accepted")) {
            System.out.println("[Kitchen] Starting to bake: " + cookie.getDescription().replace(", ", " + ") + ".");
        } else if (message.contains("cancelled")) {
            System.out.println("[Kitchen] Order cancelled. Nothing to bake.");
        }
    }

    private String getLastExtra(Cookie cookie) {
        if (cookie instanceof CookieDecorator) {
            Cookie inner = ((CookieDecorator) cookie).getCookie();
            return cookie.getDescription().substring(inner.getDescription().length() + 2);
        }
        return "extra";
    }
}
