package before;

import model.Paket;
import product.AnterajaKurir;
import product.JneKurir;
import product.JntKurir;
import product.SicepatKurir;

public class KirimServiceBefore {
    public void kirim(Paket p, String kode) {
        if (kode.equals("jne"))
            new JneKurir().kirim(p);
        else if (kode.equals("jnt"))
            new JntKurir().kirim(p);
        else if (kode.equals("sicepat"))
            new SicepatKurir().kirim(p);
        else if (kode.equals("anteraja"))
            new AnterajaKurir().kirim(p);
    }

    public void lacak(Paket p, String kode) {
        if (kode.equals("jne"))
            new JneKurir().lacak(p);
        else if (kode.equals("jnt"))
            new JntKurir().lacak(p);
        else if (kode.equals("sicepat"))
            new SicepatKurir().lacak(p);
        else if (kode.equals("anteraja"))
            new AnterajaKurir().lacak(p);
    }
}
