public class CashPayment implements Payable {
    private double cash;

    public CashPayment(double cash) {
        this.cash = cash;
    }

    @Override
    public void pay(double amount) {
        double change = (Math.round(cash * 100) - Math.round(amount * 100)) / 100.0;
        System.out.printf("Paid $%.2f in cash. Your change is $%.2f.%n", amount, change);    }
}
