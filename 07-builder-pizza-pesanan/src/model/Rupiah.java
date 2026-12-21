package model;

import java.util.Locale;

public class Rupiah {
    public static String format(long n) {
        return "Rp" + String.format(Locale.GERMANY, "%,d", n);
    }
}
