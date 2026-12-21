package factorymethod;

import model.Paket;
import product.Kurir;

public abstract class Pengiriman {
    protected abstract Kurir create();

    public void kirimPaket(Paket p) {
        create().kirim(p);
    }
}
