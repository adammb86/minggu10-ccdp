package simplefactory;

import product.EWalletGateway;
import product.KartuKreditGateway;
import product.PaymentGateway;
import product.QrisGateway;
import product.TransferBankGateway;

public class GatewayFactory {
    public static PaymentGateway create(String metode) {
        switch (metode) {
            case "transfer": return new TransferBankGateway();
            case "ewallet": return new EWalletGateway();
            case "kartu": return new KartuKreditGateway();
            case "qris": return new QrisGateway();
            default: throw new IllegalArgumentException("metode tidak dikenal: " + metode);
        }
    }
}
