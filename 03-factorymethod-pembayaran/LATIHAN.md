# Latihan – Pembayaran Toko Online (Factory Method)

> Kerjakan dulu sebelum membuka KUNCI_JAWABAN.md.
> Tempat mengerjakan: buat package `latihan.latihanN` di `src/`.

## Latihan 1 – PayLater (⭐)
**Pattern:** Factory Method
**Tujuan:** Menambah metode pembayaran baru tanpa mengedit class lama.
**Soal:** Toko menambah PayLater: biaya admin 2,5% dan pembayaran dicicil 3x. Buat `PayLaterGateway implements product.PaymentGateway` dan `PayLaterCheckout extends factorymethod.Checkout`, lalu demo dengan pesanan INV-001.
**Batasan:** Tidak boleh mengedit class apa pun di `product/`, `before/`, `simplefactory/`, atau `factorymethod/`.
**Petunjuk:**
1. Admin = `p.getTotal() * 25 / 1000`; bayar = `"cicilan 3x Rp" + (p.getTotal() + hitungBiayaAdmin(p)) / 3`.
2. `createGateway()` di `PayLaterCheckout` mengembalikan `new PayLaterGateway()`.
**Output yang diharapkan:**
```
[PayLater]      Pesanan #INV-001 Rp150000 + admin Rp3750 -> cicilan 3x Rp51250
```

## Latihan 2 – Aturan bersama (⭐⭐)
**Pattern:** Factory Method (template sederhana)
**Tujuan:** Menulis aturan bersama satu kali agar berlaku di semua metode.
**Soal:** Semua transaksi di bawah Rp10.000 ditolak. Tulis aturannya **satu kali** di `Checkout` (salinan di package `latihan.latihan2`) sehingga semua concrete checkout ikut menolak. Jika ditolak, cetak `"Ditolak: minimal transaksi Rp10000 (pesanan #<id> Rp<total>)"` dan hentikan proses.
**Batasan:** Jangan mengubah class di `factorymethod/` asli; buat salinan di package latihan.
**Petunjuk:** Cek total di awal `prosesPembayaran` sebelum memanggil `createGateway()`. Demo: INV-001 Rp150000 via E-Wallet (lolos) dan INV-002 Rp5000 via QRIS (ditolak).
**Output yang diharapkan:**
```
[E-Wallet]      Pesanan #INV-001 Rp150000 + admin Rp1500 -> push notifikasi ke 0812-2222
Ditolak: minimal transaksi Rp10000 (pesanan #INV-002 Rp5000)
```

## Latihan 3 – Hitung biaya perubahan (⭐⭐, tertulis)
**Pattern:** Factory Method (analisis)
**Tujuan:** Membandingkan biaya perubahan antara tiga versi kode.
**Soal:** Jika PayLater ditambahkan ke **ketiga** versi (Before, Simple Factory, Factory Method), isi tabel berikut. Perubahan pada class demo **tidak dihitung**.

| Versi | File baru | File lama diedit | Method diedit |
| --- | --- | --- | --- |
| Before (`CheckoutServiceBefore`) | ... | ... | ... |
| Simple Factory (`GatewayFactory`) | ... | ... | ... |
| Factory Method (`Checkout` + subclasses) | ... | ... | ... |

Kemudian tulis kesimpulan: apa yang ditukar Factory Method dibanding Simple Factory?
**Petunjuk:** Lihat berapa method di `CheckoutServiceBefore` yang berisi if/else yang sama, dan apa yang diedit di `GatewayFactory`.
**Output yang diharapkan:** tidak ada (jawaban tertulis).

## Latihan 4 – Memilih creator saat runtime (⭐⭐⭐)
**Pattern:** Factory Method (+ registry)
**Tujuan:** Memilih creator lewat input string di satu tempat saja.
**Soal:** Pengguna mengetik metode (`"transfer"`, `"ewallet"`, `"kartu"`, `"qris"`). Buat `CheckoutRegistry` di package `latihan.latihan4` yang memetakan string ke pembuat `Checkout` dan dipilih lewat `pilih(String)`. Metode tak dikenal dilempar sebagai `IllegalArgumentException` dengan pesan `"Metode tidak dikenal: " + metode`.
**Batasan:** Pemilihan (mapping string -> class) hanya boleh ditulis di **satu tempat**; class `factorymethod.*` tidak boleh diedit
**Petunjuk:**
1. Pakai `Map<String, Supplier<Checkout>>` yang diisi di blok `static` dengan method reference seperti `TransferBankCheckout::new`.
2. Demo: input `"qris"` (cetak `"Input: qris"` lalu proses) dan `"bitcoin"` (cetak `"Input: bitcoin"` lalu pesan error).
**Output yang diharapkan:**
```
Input: qris
[QRIS]          Pesanan #INV-001 Rp150000 + admin Rp1050 -> tampilkan kode QR
Input: bitcoin
Metode tidak dikenal: bitcoin
```
