package factorymethod;

import product.JntKurir;
import product.Kurir;

public class JntPengiriman extends Pengiriman {
    protected Kurir create() {
        return new JntKurir();
    }
}
