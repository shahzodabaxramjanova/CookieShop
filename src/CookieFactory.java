public class CookieFactory {

    public static Cookie createCookie(int choice) {
        switch (choice) {
            case 1:
                return new ChocolateChipCookie();
            case 2:
                return new OatmealCookie();
            case 3:
                return new ButterCookie();
            default:
                return null;
        }
    }
}