package kuncijawaban.latihan1;

import factorymethod.Checkout;
import product.PaymentGateway;

public class PayLaterCheckout extends Checkout {
    protected PaymentGateway createGateway() {
        return new PayLaterGateway();
    }
}
