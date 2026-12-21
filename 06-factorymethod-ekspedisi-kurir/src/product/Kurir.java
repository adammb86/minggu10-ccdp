package product;

import model.Paket;

public interface Kurir {
    void kirim(Paket paket);

    void lacak(Paket paket);
}
