package simplefactory;

import product.AnterajaKurir;
import product.JneKurir;
import product.JntKurir;
import product.Kurir;
import product.SicepatKurir;

public class KurirFactory {
    public static Kurir create(String kode) {
        switch (kode) {
            case "jne": return new JneKurir();
            case "jnt": return new JntKurir();
            case "sicepat": return new SicepatKurir();
            case "anteraja": return new AnterajaKurir();
            default: throw new IllegalArgumentException("kurir tidak dikenal: " + kode);
        }
    }
}
