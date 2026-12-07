public class CookieFactory {

    public static Cookie createCookie(int choice) {
        switch (choice) {
            case 1:
                return new ChocolateChipCookie("Chocolate Chip Cookie", 2.50);
            case 2:
                return new OatmealCookie("Oatmeal Cookie", 2.00);
            case 3:
                return new ButterCookie("Butter Cookie", 1.80);
            default:
                return null;
        }
    }
}
