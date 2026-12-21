package factorymethod;

import model.Pesanan;
import product.PaymentGateway;

public abstract class Checkout {
    protected abstract PaymentGateway createGateway();

    public void prosesPembayaran(Pesanan p) {
        PaymentGateway g = createGateway();
        System.out.println(g.ringkasan(p));
    }
}
