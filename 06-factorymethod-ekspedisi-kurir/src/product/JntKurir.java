package product;

import model.Paket;

public class JntKurir implements Kurir {
    public void kirim(Paket paket) {
        System.out.println("[J&T] kirim " + paket.getId() + " ke " + paket.getAlamat());
    }

    public void lacak(Paket paket) {
        System.out.println("[J&T] lacak " + paket.getId() + ": dalam perjalanan");
    }
}
