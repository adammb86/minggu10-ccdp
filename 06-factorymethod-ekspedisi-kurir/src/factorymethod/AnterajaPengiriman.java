package factorymethod;

import product.AnterajaKurir;
import product.Kurir;

public class AnterajaPengiriman extends Pengiriman {
    protected Kurir create() {
        return new AnterajaKurir();
    }
}
