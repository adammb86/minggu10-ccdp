package singleton.cookies;

public class Cookies {
    private static Cookies cookies;

    private Cookies() {
        System.out.println("Cookies object created");
    }

    public static synchronized Cookies getCookies() {
        if (cookies == null) cookies = new Cookies();
        return cookies;
    }

    public void lakukanSesuatu() {
        System.out.println("Cookies is doing something");
    }
}
