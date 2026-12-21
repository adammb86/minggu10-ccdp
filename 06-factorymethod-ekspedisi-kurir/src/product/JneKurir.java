package product;

import model.Paket;

public class JneKurir implements Kurir {
    public void kirim(Paket paket) {
        System.out.println("[JNE] kirim " + paket.getId() + " ke " + paket.getAlamat());
    }

    public void lacak(Paket paket) {
        System.out.println("[JNE] lacak " + paket.getId() + ": dalam perjalanan");
    }
}
