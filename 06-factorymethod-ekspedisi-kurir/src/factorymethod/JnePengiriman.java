package factorymethod;

import product.JneKurir;
import product.Kurir;

public class JnePengiriman extends Pengiriman {
    protected Kurir create() {
        return new JneKurir();
    }
}
