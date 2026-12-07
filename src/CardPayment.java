public class CardPayment implements Payable {
    private String lastDigits;

    public CardPayment(String lastDigits) {
        this.lastDigits = lastDigits;
    }

    @Override
    public void pay(double amount) {
        System.out.printf("Paid $%.2f by card **** ***** ***** %s.%n", amount, lastDigits);
    }
}
