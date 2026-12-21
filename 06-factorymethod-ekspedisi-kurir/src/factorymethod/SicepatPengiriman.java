package factorymethod;

import product.Kurir;
import product.SicepatKurir;

public class SicepatPengiriman extends Pengiriman {
    protected Kurir create() {
        return new SicepatKurir();
    }
}
