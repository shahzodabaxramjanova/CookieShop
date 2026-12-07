import java.util.Locale;
import java.util.Scanner;

public class Main {
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        System.out.println("Hi, welcome to the Cookie Shop.");
        System.out.print("What is your name?: ");
        String name = readLine();
        if (name.isEmpty()) {
            name = "Guest";
        }

        System.out.println();
        System.out.println("Which cookie would you like today?");
        System.out.printf("1. Chocolate Chip Cookie ($%.2f)%n", ChocolateChipCookie.PRICE);
        System.out.printf("2. Oatmeal Cookie ($%.2f)%n", OatmealCookie.PRICE);
        System.out.printf("3. Butter Cookie ($%.2f)%n", ButterCookie.PRICE);
        int cookieChoice = readChoice(1, 3);

        Order order = new Order(CookieFactory.createCookie(cookieChoice));
        order.addObserver(new CustomerNotifier(name));
        order.addObserver(new KitchenNotifier());
        order.start();

        boolean customising = true;
        while (customising) {
            System.out.println();
            System.out.println("Let's make your cookie special:");
            System.out.printf("1. Add Sprinkles (+$%.2f)%n", Sprinkles.PRICE);
            System.out.printf("2. Add Nuts (+$%.2f)%n", Nuts.PRICE);
            System.out.printf("3. Add Extra Chocolate (+$%.2f)%n", ExtraChocolate.PRICE);
            System.out.printf("4. Add Caramel Glaze (+$%.2f)%n", CaramelGlaze.PRICE);
            System.out.printf("5. Add Honey Glaze (+$%.2f)%n", HoneyGlaze.PRICE);
            System.out.println("6. Remove the last extra");
            System.out.println("7. Done");
            int choice = readChoice(1, 7);

            switch (choice) {
                case 1:
                    order.addTopping(new Sprinkles(order.getCookie()));
                    break;
                case 2:
                    order.addTopping(new Nuts(order.getCookie()));
                    break;
                case 3:
                    order.addTopping(new ExtraChocolate(order.getCookie()));
                    break;
                case 4:
                    order.addTopping(new CaramelGlaze(order.getCookie()));
                    break;
                case 5:
                    order.addTopping(new HoneyGlaze(order.getCookie()));
                    break;
                case 6:
                    order.undo();
                    break;
                default:
                    customising = false;
            }
        }

        System.out.println();
        order.printReceipt(name);
        System.out.println("1. Confirm");
        System.out.println("2. Cancel");
        if (readChoice(1, 2) == 2) {
            order.cancel();
            System.out.println("See you next time. Have a good day.");
            return;
        }

        System.out.println();
        System.out.println("How would you like to pay?");
        System.out.println("1. Cash");
        System.out.println("2. Card");
        Payable payment;
        if (readChoice(1, 2) == 1) {
            payment = new CashPayment(readCash(order.getTotal()));
        } else {
            payment = new CardPayment(readCardDigits());
        }
        payment.pay(order.getTotal());
        order.place();
        System.out.println("Bon appetit and have a cookie day.");
    }

    private static String readLine() {
        if (!scanner.hasNextLine()) {
            System.out.println();
            System.out.println("No more input. Goodbye.");
            System.exit(0);
        }
        return scanner.nextLine().trim();
    }

    private static int readChoice(int min, int max) {
        while (true) {
            System.out.print("Enter your choice (" + min + "-" + max + "): ");
            String input = readLine();
            if (input.matches("\\d{1,2}")) {
                int number = Integer.parseInt(input);
                if (number >= min && number <= max) {
                    return number;
                }
            }
            System.out.println("Please choose a number from " + min + " to " + max + ".");
        }
    }

    private static double readCash(double total) {
        while (true) {
            System.out.printf("Enter the cash amount (at least $%.2f): ", total);
            String input = readLine().replace(',', '.');
            if (input.matches("\\d{1,6}(\\.\\d{1,2})?")) {
                double cash = Double.parseDouble(input);
                if (Math.round(cash * 100) >= Math.round(total * 100)) {
                    return cash;
                }
                System.out.println("Sorry, that is not enough. Please try again.");
            } else {
                System.out.println("Please enter a valid amount, for example 5 or 5.50.");
            }
        }
    }

    private static String readCardDigits() {
        while (true) {
            System.out.print("Enter the last 4 digits of your card: ");
            String input = readLine();
            if (input.matches("\\d{4}")) {
                return input;
            }
            System.out.println("Please enter just the last 4 digits.");
        }
    }
}
