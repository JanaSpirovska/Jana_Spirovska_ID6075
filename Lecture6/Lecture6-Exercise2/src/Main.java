public class Main {
    public static void main(String[] args) {
        Cookie regularCookie = new Cookie();
        regularCookie.print();

        System.out.println();

        ChocolateCookie chocCookie = new ChocolateCookie(70.0, "Heart", 50.0);
        chocCookie.print();

        System.out.println();

        ChocolateCookieWithExtras chocCookieExtras = new ChocolateCookieWithExtras(70.0, "Square", 60.0, "Hazelnuts");
        chocCookieExtras.print();
    }
}