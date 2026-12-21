package kuncijawaban.latihan2;

import product.PaymentGateway;
import product.QrisGateway;

public class QrisCheckout extends Checkout {
    protected PaymentGateway createGateway() {
        return new QrisGateway();
    }
}
