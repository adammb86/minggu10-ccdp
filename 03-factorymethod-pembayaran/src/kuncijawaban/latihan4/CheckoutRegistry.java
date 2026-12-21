package kuncijawaban.latihan4;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Supplier;

import factorymethod.Checkout;
import factorymethod.EWalletCheckout;
import factorymethod.KartuKreditCheckout;
import factorymethod.QrisCheckout;
import factorymethod.TransferBankCheckout;

public class CheckoutRegistry {
    private static final Map<String, Supplier<Checkout>> DAFTAR = new LinkedHashMap<>();

    static {
        DAFTAR.put("transfer", TransferBankCheckout::new);
        DAFTAR.put("ewallet", EWalletCheckout::new);
        DAFTAR.put("kartu", KartuKreditCheckout::new);
        DAFTAR.put("qris", QrisCheckout::new);
    }

    public static Checkout pilih(String metode) {
        Supplier<Checkout> s = DAFTAR.get(metode);
        if (s == null) {
            throw new IllegalArgumentException("Metode tidak dikenal: " + metode);
        }
        return s.get();
    }
}
