package product;

import model.Paket;

public class AnterajaKurir implements Kurir {
    public void kirim(Paket paket) {
        System.out.println("[AnterAja] kirim " + paket.getId() + " ke " + paket.getAlamat());
    }

    public void lacak(Paket paket) {
        System.out.println("[AnterAja] lacak " + paket.getId() + ": dalam perjalanan");
    }
}
