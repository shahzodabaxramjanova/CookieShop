public class CustomerNotifier implements OrderObserver {
    private String customerName;

    public CustomerNotifier(String customerName) {
        this.customerName = customerName;
    }

    @Override
    public void update(String message) {
        System.out.println("[Notification for " + customerName + "] " + message);
    }
}
