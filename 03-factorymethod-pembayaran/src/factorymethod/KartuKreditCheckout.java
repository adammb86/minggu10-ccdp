package factorymethod;

import product.KartuKreditGateway;
import product.PaymentGateway;

public class KartuKreditCheckout extends Checkout {
    protected PaymentGateway createGateway() {
        return new KartuKreditGateway();
    }
}
