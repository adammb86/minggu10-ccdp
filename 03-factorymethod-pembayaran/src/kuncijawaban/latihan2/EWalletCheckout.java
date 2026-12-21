package kuncijawaban.latihan2;

import product.EWalletGateway;
import product.PaymentGateway;

public class EWalletCheckout extends Checkout {
    protected PaymentGateway createGateway() {
        return new EWalletGateway();
    }
}
