package singleton.cookies;

public class CookiesDemo {
    public static void main(String[] args) {
        Cookies c1 = Cookies.getCookies();
        c1.lakukanSesuatu();
        Cookies c2 = Cookies.getCookies();
        c2.lakukanSesuatu();
        System.out.println("Same object? " + (c1 == c2));
    }
}
