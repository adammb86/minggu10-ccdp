package product;

import model.Paket;

public class SicepatKurir implements Kurir {
    public void kirim(Paket paket) {
        System.out.println("[SiCepat] kirim " + paket.getId() + " ke " + paket.getAlamat());
    }

    public void lacak(Paket paket) {
        System.out.println("[SiCepat] lacak " + paket.getId() + ": dalam perjalanan");
    }
}
