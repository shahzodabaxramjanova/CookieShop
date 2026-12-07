public class KitchenNotifier implements OrderObserver {

    @Override
    public void update(String message) {
        System.out.println("[Kitchen] " + message);
    }
}
