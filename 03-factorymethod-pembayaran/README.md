# Factory Method – Pembayaran Toko Online

Factory Method adalah pattern pembuatan objek ketika kelas induk punya method `create()` abstract, dan setiap subclass memutuskan objek yang akan dibuat. Domain: toko online dengan metode pembayaran Transfer Bank, E-Wallet, Kartu Kredit, kemudian bertambah QRIS.

## Posisi di Alur Belajar
Tahap 5–7 pada Alur Belajar Minggu 10 (lihat [../README.md](../README.md)). Kerjakan setelah mengikuti kasus Factory Method di slide lewat Proyek 1.

## Masalah (Before)
Pilihan metode tersebar di banyak method; menambah QRIS berarti mengedit semua salinan if/else:

```java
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
// blok yang sama disalin di refund() dan cetakStruk()
```

Output `before.BeforeDemo`:

```text
[Transfer Bank] Pesanan #INV-001 Rp150000 + admin Rp4000 -> menunggu transfer ke VA 8808-001
[E-Wallet]      Pesanan #INV-001 Rp150000 + admin Rp1500 -> push notifikasi ke 0812-2222
[Kartu Kredit]  Pesanan #INV-001 Rp150000 + admin Rp4500 -> otorisasi kartu **** 1234
[QRIS]          Pesanan #INV-001 Rp150000 + admin Rp1050 -> tampilkan kode QR
[Refund E-Wallet] Pesanan #INV-001 Rp150000 dikembalikan
[Struk Kartu Kredit] Pesanan #INV-001 total Rp154500
```

## Solusi (After)
```java
public abstract class Checkout {
    protected abstract PaymentGateway createGateway();

    public void prosesPembayaran(Pesanan p) {
        PaymentGateway g = createGateway();
        System.out.println(g.ringkasan(p));
    }
}

public class QrisCheckout extends Checkout {
    protected PaymentGateway createGateway() {
        return new QrisGateway();
    }
}
```

Output `factorymethod.FactoryMethodDemo`:

```text
[Transfer Bank] Pesanan #INV-001 Rp150000 + admin Rp4000 -> menunggu transfer ke VA 8808-001
[E-Wallet]      Pesanan #INV-001 Rp150000 + admin Rp1500 -> push notifikasi ke 0812-2222
[Kartu Kredit]  Pesanan #INV-001 Rp150000 + admin Rp4500 -> otorisasi kartu **** 1234
[QRIS]          Pesanan #INV-001 Rp150000 + admin Rp1050 -> tampilkan kode QR
```

## Tambah QRIS: Before vs Simple Factory vs Factory Method
| Versi | File baru | File lama diedit | Method diedit |
| --- | --- | --- | --- |
| Before (`CheckoutServiceBefore`) | 1 (`QrisGateway`) | 1 | 3 (`bayar`, `refund`, `cetakStruk`) |
| Simple Factory (`GatewayFactory`) | 1 (`QrisGateway`) | 1 | 1 (`create`) |
| Factory Method (`Checkout` + subclasses) | 2 (`QrisGateway`, `QrisCheckout`) | 0 | 0 |

Factory Method menukar edit dengan class tambahan: tipe baru tidak menyentuh kode yang sudah teruji (slide 23).

## Diagram Class

```mermaid
classDiagram
    class Pelanggan {
        -nama : String
        -telepon : String
        -digitKartu : String
        +Pelanggan(nama, telepon, digitKartu)
        +getNama() String
        +getTelepon() String
        +getDigitKartu() String
    }
    class Pesanan {
        -id : String
        -pelanggan : Pelanggan
        -total : long
        +Pesanan(id, pelanggan, total)
        +getId() String
        +getPelanggan() Pelanggan
        +getTotal() long
    }
    class PaymentGateway {
        <<interface>>
        +nama() String
        +hitungBiayaAdmin(p: Pesanan) long
        +bayar(p: Pesanan) String
        +ringkasan(p: Pesanan) String
    }
    class TransferBankGateway {
        +nama() String
        +hitungBiayaAdmin(p: Pesanan) long
        +bayar(p: Pesanan) String
    }
    class EWalletGateway {
        +nama() String
        +hitungBiayaAdmin(p: Pesanan) long
        +bayar(p: Pesanan) String
    }
    class KartuKreditGateway {
        +nama() String
        +hitungBiayaAdmin(p: Pesanan) long
        +bayar(p: Pesanan) String
    }
    class QrisGateway {
        +nama() String
        +hitungBiayaAdmin(p: Pesanan) long
        +bayar(p: Pesanan) String
    }
    class Checkout {
        <<abstract>>
        #createGateway() PaymentGateway
        +prosesPembayaran(p: Pesanan)
    }
    class TransferBankCheckout {
        #createGateway() PaymentGateway
    }
    class EWalletCheckout {
        #createGateway() PaymentGateway
    }
    class KartuKreditCheckout {
        #createGateway() PaymentGateway
    }
    class QrisCheckout {
        #createGateway() PaymentGateway
    }
    class GatewayFactory {
        +create(metode: String)$ PaymentGateway
    }
    class CheckoutServiceBefore {
        +bayar(p: Pesanan, metode: String)
        +refund(p: Pesanan, metode: String)
        +cetakStruk(p: Pesanan, metode: String)
    }
    TransferBankGateway ..|> PaymentGateway
    EWalletGateway ..|> PaymentGateway
    KartuKreditGateway ..|> PaymentGateway
    QrisGateway ..|> PaymentGateway
    TransferBankCheckout --|> Checkout
    EWalletCheckout --|> Checkout
    KartuKreditCheckout --|> Checkout
    QrisCheckout --|> Checkout
    Checkout ..> PaymentGateway : creates
    Checkout ..> Pesanan
    GatewayFactory ..> PaymentGateway : creates
    CheckoutServiceBefore ..> PaymentGateway : creates
    CheckoutServiceBefore ..> Pesanan
    PaymentGateway ..> Pesanan
    Pesanan --> Pelanggan
```

## Diagram Alur
```mermaid
flowchart TD
    P[Pesanan INV-001] --> C[QrisCheckout.prosesPembayaran]
    C --> G[createGateway menghasilkan QrisGateway]
    G --> R[ringkasan menghitung admin + bayar]
    R --> O[cetak QRIS Pesanan INV-001 ... tampilkan kode QR]
```

## Pemetaan Komponen
| Peran pattern | Class |
| --- | --- |
| Product | `product.PaymentGateway` (interface) |
| Concrete product | `TransferBankGateway`, `EWalletGateway`, `KartuKreditGateway`, `QrisGateway` |
| Creator | `factorymethod.Checkout` (abstract) |
| Concrete creator | `TransferBankCheckout`, `EWalletCheckout`, `KartuKreditCheckout`, `QrisCheckout` |

## Struktur Folder
```text
src/
├── Main.java
├── model/          Pelanggan, Pesanan
├── product/        PaymentGateway, TransferBankGateway, EWalletGateway, KartuKreditGateway, QrisGateway
├── before/         CheckoutServiceBefore, BeforeDemo
├── simplefactory/  GatewayFactory, SimpleFactoryDemo
├── factorymethod/  Checkout, TransferBankCheckout, EWalletCheckout, KartuKreditCheckout, QrisCheckout, FactoryMethodDemo
└── kuncijawaban/   latihan1, latihan2, latihan4
```

## Urutan Pembuatan Class (Buat Ulang dari Nol)
### Persiapan
`File > New > Project...` -> Java -> Build system IntelliJ -> JDK 25 -> tentukan Location -> hapus centang *Add sample code* -> buat package `model`, `product`, dst.

### Langkah 2 – Model
**File:** `src/model/Pelanggan.java`, `Pesanan.java`
**Kenapa sekarang:** data pesanan dan pelanggan dipakai semua demo.
**Tulis:** `Pelanggan` dengan field `nama`, `telepon`, `digitKartu` + constructor 3 argumen + getter; `Pesanan` dengan field `String id`, `Pelanggan pelanggan`, `long total` + constructor + getter.
**Cek:** kompilasi tanpa error.

### Langkah 3 – PaymentGateway (product dibuat pertama)
**File:** `src/product/PaymentGateway.java`
**Kenapa sekarang:** semua versi bergantung pada product.
**Tulis:**
```java
package product;

import model.Pesanan;

public interface PaymentGateway {
    String nama();

    long hitungBiayaAdmin(Pesanan p);

    String bayar(Pesanan p);

    default String ringkasan(Pesanan p) {
        return String.format("%-15s Pesanan #%s Rp%d + admin Rp%d -> %s", "[" + nama() + "]",
                p.getId(), p.getTotal(), hitungBiayaAdmin(p), bayar(p));
    }
}
```
**Cek:** kompilasi tanpa error.

### Langkah 4 – Tiga concrete product
**File:** `src/product/TransferBankGateway.java`, `EWalletGateway.java`, `KartuKreditGateway.java`
**Kenapa sekarang:** tiga metode awal.
**Tulis:** Transfer Bank (admin 4000, bayar ke VA), E-Wallet (admin `total * 1 / 100`, push notifikasi), Kartu Kredit (admin `total * 3 / 100`, otorisasi kartu).
**Cek:** kompilasi tanpa error.

### Langkah 5 – CheckoutServiceBefore (3 method) -> BeforeDemo
**File:** `src/before/*`
**Kenapa sekarang:** memperlihatkan if/else yang disalin di tiga method.
**Tulis:** `bayar`, `refund`, `cetakStruk` dengan if/else yang sama untuk 3 kunci (transfer, ewallet, kartu); kunci tak dikenal tidak mencetak apa pun; demo memanggil ketiganya.
**Cek:** Run -> 3 method jalan.

### Langkah 6 – [Kebutuhan baru] QrisGateway + cabang qris di 3 method
**File:** `src/product/QrisGateway.java` + `before/CheckoutServiceBefore.java` (3 method)
**Kenapa sekarang:** mensimulasikan metode baru: 1 file baru + 3 method diedit.
**Tulis:** QrisGateway (admin `total * 7 / 1000`, tampilkan kode QR); tambah `else if (metode.equals("qris")) { PaymentGateway g = new QrisGateway(); ... }` di ketiga method; demo memanggil `bayar(p, "qris")`.
**Cek:** output final 6 baris. *Berapa file lama yang kamu edit?* Jawaban: 1 file, 3 method.

### Langkah 7 – GatewayFactory -> SimpleFactoryDemo
**File:** `src/simplefactory/*`
**Kenapa sekarang:** slide 20: semua `new` dipindah ke satu method.
**Tulis:** `GatewayFactory.create(String metode)` dengan `switch` klasik 4 kunci dan `default: throw new IllegalArgumentException("metode tidak dikenal: " + metode);` demo mencetak `GatewayFactory.create(k).ringkasan(p)` untuk 4 kunci lalu try `create("gopay")` catch -> `"Error: " + e.getMessage()`.
**Cek:** 4 metode + error; salah ketik gagal cepat dengan exception.

### Langkah 8 – Checkout (abstract creator)
**File:** `src/factorymethod/Checkout.java`
**Kenapa sekarang:** induk yang memegang alur proses; subclass yang memilih gateway.
**Tulis:**
```java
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
```
**Cek:** kompilasi tanpa error.

### Langkah 9 – Tiga concrete creator -> FactoryMethodDemo (tanpa QRIS dulu)
**File:** `src/factorymethod/TransferBankCheckout.java`, `EWalletCheckout.java`, `KartuKreditCheckout.java`, `FactoryMethodDemo.java`
**Kenapa sekarang:** tiga subclass awal; QRIS menyusul di langkah 10.
**Tulis:** masing-masing `extends Checkout` dengan `createGateway()` mengembalikan gateway pasangannya; demo dengan array berisi 3 checkout.
**Cek:** 3 baris output.

### Langkah 10 – [Kebutuhan baru] QrisCheckout + tambah ke array
**File:** `src/factorymethod/QrisCheckout.java` + `FactoryMethodDemo.java` (array)
**Kenapa sekarang:** metode baru = class baru, 0 class lama diedit.
**Tulis:** `QrisCheckout extends Checkout` dengan `createGateway()` mengembalikan `new QrisGateway()`; tambah `new QrisCheckout()` ke array demo.
**Cek:** output final 4 baris. *Berapa file lama yang kamu edit?* Jawaban: 0.

**Checkpoint:** output `FactoryMethodDemo` sama dengan slide; pembuatan berada di satu `createGateway()` per subclass.

### Langkah 11 – Main
**File:** `src/Main.java`
**Kenapa sekarang:** merangkai semua demo.
**Tulis:** judul + demo berurutan: `=== Before ===`, `=== Simple Factory ===`, `=== Factory Method ===`, dengan baris kosong setelah tiap demo.
**Cek:** Run -> semua demo tampil berurutan.

## Cara Menjalankan
**IntelliJ:** klik kanan class demo (mis. `factorymethod.FactoryMethodDemo`) > Run.

**Terminal:**
```bash
export JAVA_HOME="/Applications/IntelliJ IDEA.app/Contents/jbr/Contents/Home"
export PATH="$JAVA_HOME/bin:$PATH"
javac -d out $(find src -name "*.java")
java -cp out factorymethod.FactoryMethodDemo
java -cp out Main
```

## Contoh Output
`before.BeforeDemo`
```text
[Transfer Bank] Pesanan #INV-001 Rp150000 + admin Rp4000 -> menunggu transfer ke VA 8808-001
[E-Wallet]      Pesanan #INV-001 Rp150000 + admin Rp1500 -> push notifikasi ke 0812-2222
[Kartu Kredit]  Pesanan #INV-001 Rp150000 + admin Rp4500 -> otorisasi kartu **** 1234
[QRIS]          Pesanan #INV-001 Rp150000 + admin Rp1050 -> tampilkan kode QR
[Refund E-Wallet] Pesanan #INV-001 Rp150000 dikembalikan
[Struk Kartu Kredit] Pesanan #INV-001 total Rp154500
```
`simplefactory.SimpleFactoryDemo`
```text
[Transfer Bank] Pesanan #INV-001 Rp150000 + admin Rp4000 -> menunggu transfer ke VA 8808-001
[E-Wallet]      Pesanan #INV-001 Rp150000 + admin Rp1500 -> push notifikasi ke 0812-2222
[Kartu Kredit]  Pesanan #INV-001 Rp150000 + admin Rp4500 -> otorisasi kartu **** 1234
[QRIS]          Pesanan #INV-001 Rp150000 + admin Rp1050 -> tampilkan kode QR
Error: metode tidak dikenal: gopay
```
`factorymethod.FactoryMethodDemo`
```text
[Transfer Bank] Pesanan #INV-001 Rp150000 + admin Rp4000 -> menunggu transfer ke VA 8808-001
[E-Wallet]      Pesanan #INV-001 Rp150000 + admin Rp1500 -> push notifikasi ke 0812-2222
[Kartu Kredit]  Pesanan #INV-001 Rp150000 + admin Rp4500 -> otorisasi kartu **** 1234
[QRIS]          Pesanan #INV-001 Rp150000 + admin Rp1050 -> tampilkan kode QR
```

## Checklist Pattern
Factory Method (slide 39):
- [x] Parent punya `abstract createGateway()` -> `Checkout`
- [x] Setiap subclass mengembalikan product-nya -> `QrisCheckout` -> `QrisGateway`, dst.
- [x] Caller tidak menulis `new XxxGateway()` -> ditulis di `createGateway()` subclass
- [x] Metode baru = subclass baru, file lama diedit 0

## Kelebihan & Biaya
Pemanggil tidak perlu tahu class gateway yang sebenarnya; metode baru menambah satu pasang class tanpa mengubah yang lama (slide 26). Biaya: satu creator ekstra per produk, lebih banyak class untuk dibaca dan diuji, dan berlebihan bila hanya ada satu jenis product.

## Kapan Tidak Dipakai
Bila hanya ada satu metode pembayaran, Factory Method berlebihan. Bila pilihan cuma by-string dan jarang berubah, `GatewayFactory` (Simple Factory) cukup. Registry (Latihan 4) menaruh pilihan di satu tempat ketika pemilihan memang terjadi saat runtime.

## Latihan
| No | Latihan | Tingkat | Tautan |
| --- | --- | --- | --- |
| 1 | PayLater | ⭐ | [LATIHAN.md](LATIHAN.md) / [KUNCI_JAWABAN.md](KUNCI_JAWABAN.md) |
| 2 | Aturan bersama | ⭐⭐ | idem |
| 3 | Hitung biaya perubahan (tertulis) | ⭐⭐ | idem |
| 4 | Memilih creator saat runtime | ⭐⭐⭐ | idem |
