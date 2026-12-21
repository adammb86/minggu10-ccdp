# Kunci Jawaban – Pembayaran Toko Online (Factory Method)

## Latihan 1 – PayLater
**Ringkasan solusi:** `PayLaterGateway` mengimplementasikan `PaymentGateway` dengan admin 2,5% dan pesan cicilan; `PayLaterCheckout` menambahkan satu subclass creator baru. Tidak ada class lama yang diedit.
**File dibuat / diubah:**

| File | Aksi |
| --- | --- |
| `kuncijawaban/latihan1/PayLaterGateway.java` | baru |
| `kuncijawaban/latihan1/PayLaterCheckout.java` | baru |
| `kuncijawaban/latihan1/Latihan1Demo.java` | baru |

**Kode inti:**
```java
public long hitungBiayaAdmin(Pesanan p) {
    return p.getTotal() * 25 / 1000;
}
public String bayar(Pesanan p) {
    return "cicilan 3x Rp" + (p.getTotal() + hitungBiayaAdmin(p)) / 3;
}

// di PayLaterCheckout
protected PaymentGateway createGateway() { return new PayLaterGateway(); }
```
**Output:**
```
[PayLater]      Pesanan #INV-001 Rp150000 + admin Rp3750 -> cicilan 3x Rp51250
```
**Kaitan dengan materi:** Slide 21–23 (metode baru = pasangan class baru, file lama diedit 0).
**Kesalahan umum:**
- Mengedit `GatewayFactory` atau `CheckoutServiceBefore` (padahal latihan khusus untuk versi Factory Method).
- Salah hitung admin: 2,5% = `total * 25 / 1000`, bukan `total * 2.5 / 100`.

## Latihan 2 – Aturan bersama
**Ringkasan solusi:** Salin `Checkout` ke package latihan dan tambah cek `p.getTotal() < 10000` di awal `prosesPembayaran` sebelum `createGateway()`. Concrete checkout E-Wallet dan QRIS (salinan) mewarisi aturan tersebut tanpa ditulis ulang.
**File dibuat / diubah:**

| File | Aksi |
| --- | --- |
| `kuncijawaban/latihan2/Checkout.java` | salinan + cek minimal transaksi |
| `kuncijawaban/latihan2/EWalletCheckout.java` | salinan, extends Checkout baru |
| `kuncijawaban/latihan2/QrisCheckout.java` | salinan, extends Checkout baru |
| `kuncijawaban/latihan2/Latihan2Demo.java` | baru |

**Kode inti:**
```java
public void prosesPembayaran(Pesanan p) {
    if (p.getTotal() < 10000) {
        System.out.println("Ditolak: minimal transaksi Rp10000 (pesanan #"
                + p.getId() + " Rp" + p.getTotal() + ")");
        return;
    }
    PaymentGateway g = createGateway();
    System.out.println(g.ringkasan(p));
}
```
**Output:**
```
[E-Wallet]      Pesanan #INV-001 Rp150000 + admin Rp1500 -> push notifikasi ke 0812-2222
Ditolak: minimal transaksi Rp10000 (pesanan #INV-002 Rp5000)
```
**Kaitan dengan materi:** Slide 26 (creator memusatkan aturan; subclass hanya memilih product).
**Kesalahan umum:**
- Menulis cek yang sama di tiap concrete checkout (aturan jadi tersebar, tidak "satu kali").
- Memanggil `createGateway()` sebelum cek, sehingga gateway dibuat padahal transaksi ditolak.

## Latihan 3 – Hitung biaya perubahan (tertulis)
**Ringkasan solusi:**

| Versi | File baru | File lama diedit | Method diedit |
| --- | --- | --- | --- |
| Before | 1 (`PayLaterGateway`) | 1 (`CheckoutServiceBefore`) | 3 (`bayar`, `refund`, `cetakStruk`) |
| Simple Factory | 1 (`PayLaterGateway`) | 1 (`GatewayFactory`) | 1 (`create`) |
| Factory Method | 2 (`PayLaterGateway`, `PayLaterCheckout`) | 0 | 0 |

**Kesimpulan:** Factory Method menukar edit dengan class tambahan: menambah metode berarti menambah class baru, tanpa menyentuh kode yang sudah teruji (slide 23). Simple Factory mengurangi edit menjadi satu method, tetapi method itu tetap diedit; Before menuntut mengedit setiap salinan if/else.
**Kaitan dengan materi:** Slide 19, 21, 23.
**Kesalahan umum:**
- Menghitung perubahan di class demo sebagai "method diedit".
- Menulis Factory Method dengan 1 file baru saja (produknya saja, lupa creator-nya).
- Menganggap Simple Factory tanpa perubahan sama sekali.

## Latihan 4 – Memilih creator saat runtime
**Ringkasan solusi:** `CheckoutRegistry` menyimpan `Map<String, Supplier<Checkout>>` yang diisi satu kali di blok `static`. `pilih(String)` mengambil supplier, melempar `IllegalArgumentException("Metode tidak dikenal: " + metode)` jika tidak ada, selain itu mengembalikan `Checkout` siap pakai. Pilihan tetap ada, tetapi hanya di satu tempat (composition root); menambah metode cukup menambah satu baris registrasi.
**File dibuat / diubah:**

| File | Aksi |
| --- | --- |
| `kuncijawaban/latihan4/CheckoutRegistry.java` | baru |
| `kuncijawaban/latihan4/Latihan4Demo.java` | baru |

**Kode inti:**
```java
private static final Map<String, Supplier<Checkout>> DAFTAR = new LinkedHashMap<>();
static {
    DAFTAR.put("transfer", TransferBankCheckout::new);
    DAFTAR.put("ewallet", EWalletCheckout::new);
    DAFTAR.put("kartu", KartuKreditCheckout::new);
    DAFTAR.put("qris", QrisCheckout::new);
}
public static Checkout pilih(String metode) {
    Supplier<Checkout> s = DAFTAR.get(metode);
    if (s == null) throw new IllegalArgumentException("Metode tidak dikenal: " + metode);
    return s.get();
}
```
**Output:**
```
Input: qris
[QRIS]          Pesanan #INV-001 Rp150000 + admin Rp1050 -> tampilkan kode QR
Input: bitcoin
Metode tidak dikenal: bitcoin
```
**Kaitan dengan materi:** Slide 20–21 (pilihan tetap ada, pertanyaannya di mana menaruhnya), slide 26 (creator dipilih lewat satu pintu).
**Kesalahan umum:**
- Membuat if/else pemilihan di dalam `Latihan4Demo` (pilihan jadi tersebar, bukan satu tempat).
- Memakai map yang urutannya acak lalu mengandalkan urutan iterasi.
