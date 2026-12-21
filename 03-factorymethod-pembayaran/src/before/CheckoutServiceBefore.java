package before;

import model.Pesanan;
import product.EWalletGateway;
import product.KartuKreditGateway;
import product.PaymentGateway;
import product.QrisGateway;
import product.TransferBankGateway;

public class CheckoutServiceBefore {
    public void bayar(Pesanan p, String metode) {
        if (metode.equals("transfer")) {
            PaymentGateway g = new TransferBankGateway();
            System.out.println(g.ringkasan(p));
        } else if (metode.equals("ewallet")) {
            PaymentGateway g = new EWalletGateway();
            System.out.println(g.ringkasan(p));
        } else if (metode.equals("kartu")) {
            PaymentGateway g = new KartuKreditGateway();
            System.out.println(g.ringkasan(p));
        } else if (metode.equals("qris")) {
            PaymentGateway g = new QrisGateway();
            System.out.println(g.ringkasan(p));
        }
    }

    public void refund(Pesanan p, String metode) {
        if (metode.equals("transfer")) {
            PaymentGateway g = new TransferBankGateway();
            System.out.println("[Refund " + g.nama() + "] Pesanan #" + p.getId() + " Rp" + p.getTotal() + " dikembalikan");
        } else if (metode.equals("ewallet")) {
            PaymentGateway g = new EWalletGateway();
            System.out.println("[Refund " + g.nama() + "] Pesanan #" + p.getId() + " Rp" + p.getTotal() + " dikembalikan");
        } else if (metode.equals("kartu")) {
            PaymentGateway g = new KartuKreditGateway();
            System.out.println("[Refund " + g.nama() + "] Pesanan #" + p.getId() + " Rp" + p.getTotal() + " dikembalikan");
        } else if (metode.equals("qris")) {
            PaymentGateway g = new QrisGateway();
            System.out.println("[Refund " + g.nama() + "] Pesanan #" + p.getId() + " Rp" + p.getTotal() + " dikembalikan");
        }
    }

    public void cetakStruk(Pesanan p, String metode) {
        if (metode.equals("transfer")) {
            PaymentGateway g = new TransferBankGateway();
            System.out.println("[Struk " + g.nama() + "] Pesanan #" + p.getId() + " total Rp" + (p.getTotal() + g.hitungBiayaAdmin(p)));
        } else if (metode.equals("ewallet")) {
            PaymentGateway g = new EWalletGateway();
            System.out.println("[Struk " + g.nama() + "] Pesanan #" + p.getId() + " total Rp" + (p.getTotal() + g.hitungBiayaAdmin(p)));
        } else if (metode.equals("kartu")) {
            PaymentGateway g = new KartuKreditGateway();
            System.out.println("[Struk " + g.nama() + "] Pesanan #" + p.getId() + " total Rp" + (p.getTotal() + g.hitungBiayaAdmin(p)));
        } else if (metode.equals("qris")) {
            PaymentGateway g = new QrisGateway();
            System.out.println("[Struk " + g.nama() + "] Pesanan #" + p.getId() + " total Rp" + (p.getTotal() + g.hitungBiayaAdmin(p)));
        }
    }
}
