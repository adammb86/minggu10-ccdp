package factorymethod;

import product.PaymentGateway;
import product.TransferBankGateway;

public class TransferBankCheckout extends Checkout {
    protected PaymentGateway createGateway() {
        return new TransferBankGateway();
    }
}
