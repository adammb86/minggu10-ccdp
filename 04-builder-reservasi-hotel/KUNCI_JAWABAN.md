# Kunci Jawaban – Reservasi Hotel (Builder)

## Latihan 1 – Late checkout
**Ringkasan solusi:** Salin `builder.Reservasi` dan `builder.ReservasiBuilder`, tambah field `lateCheckout` (default false) di builder dan produk, method `.lateCheckout()` yang mengembalikan `this`. Di `build()`, setelah total dihitung, tambahkan Rp150.000 jika `lateCheckout`. `toString()` menyisipkan bagian late checkout setelah extra bed.
**File dibuat / diubah:**

| File | Aksi |
| --- | --- |
| `kuncijawaban/latihan1/Reservasi.java` | salinan + field `lateCheckout` |
| `kuncijawaban/latihan1/ReservasiBuilder.java` | salinan + field & method `lateCheckout` |
| `kuncijawaban/latihan1/Latihan1Demo.java` | baru |

**Kode inti:**
```java
public ReservasiBuilder lateCheckout() { lateCheckout = true; return this; }

// di build(), setelah menghitung total:
if (lateCheckout) {
    total = total + 150000;
}

// toString() setelah bagian extra bed:
", late checkout " + (lateCheckout ? "ya" : "tidak")
```
**Output:**
```
Reservasi Sinta: DELUXE, 2 malam, 3 tamu, sarapan ya, extra bed ya, late checkout ya, total Rp2.450.000, catatan: Kamar lantai atas
```
**Kaitan dengan materi:** Slide 31–33 (opsi baru = langkah baru, pemanggil lama tidak berubah).
**Kesalahan umum:**
- Menghitung tambahan biaya di method `lateCheckout()` (perhitungan total tetap milik `build()`).
- Menambah setter agar bisa mengubah `lateCheckout` setelah objek jadi.

## Latihan 2 – Aturan baru
**Ringkasan solusi:** Salin `builder.Reservasi` dan `builder.ReservasiBuilder` dan tambah validasi SUITE di `build()` setelah aturan `jumlahMalam`: `if (tipeKamar == TipeKamar.SUITE && jumlahMalam < 2) throw new IllegalStateException("SUITE minimal 2 malam");`
**File dibuat / diubah:**

| File | Aksi |
| --- | --- |
| `kuncijawaban/latihan2/Reservasi.java` | salinan |
| `kuncijawaban/latihan2/ReservasiBuilder.java` | salinan + validasi SUITE |
| `kuncijawaban/latihan2/Latihan2Demo.java` | baru |

**Kode inti:**
```java
if (jumlahMalam <= 0) {
    throw new IllegalStateException("jumlahMalam harus lebih dari 0");
}
if (tipeKamar == TipeKamar.SUITE && jumlahMalam < 2) {
    throw new IllegalStateException("SUITE minimal 2 malam");
}
```
**Output:**
```
Ditolak: SUITE minimal 2 malam
Reservasi Sinta: SUITE, 2 malam, 2 tamu, sarapan tidak, extra bed tidak, total Rp3.000.000
```
**Kaitan dengan materi:** Slide 31, 33 (satu tempat pemeriksaan sebelum objek dibuat).
**Kesalahan umum:**
- Meletakkan validasi di method `jumlahMalam(int)` sehingga validasi terpencar.
- Melupa cek kapasitas setelah menambah aturan sehingga aturan lama berubah urutannya.

## Latihan 3 – Ubah reservasi tanpa setter
**Ringkasan solusi:** Salin `builder.Reservasi` dan `builder.ReservasiBuilder`, lalu tambah `public ReservasiBuilder toBuilder()` yang membuat `new ReservasiBuilder(tamu, tipeKamar, checkIn)` lalu menyalin semua field opsional lewat method builder publik. Objek asli tetap immutable; salinan dimodifikasi lewat builder.
**File dibuat / diubah:**

| File | Aksi |
| --- | --- |
| `kuncijawaban/latihan3/Reservasi.java` | salinan + method `toBuilder()` |
| `kuncijawaban/latihan3/ReservasiBuilder.java` | salinan |
| `kuncijawaban/latihan3/Latihan3Demo.java` | baru |

**Kode inti:**
```java
public ReservasiBuilder toBuilder() {
    ReservasiBuilder b = new ReservasiBuilder(tamu, tipeKamar, checkIn);
    b.jumlahMalam(jumlahMalam);
    b.jumlahTamu(jumlahTamu);
    if (sarapan) {
        b.denganSarapan();
    }
    if (extraBed) {
        b.denganExtraBed();
    }
    b.permintaanKhusus(permintaanKhusus);
    b.kodeVoucher(kodeVoucher);
    return b;
}
```
**Output:**
```
Asli: 2 malam, total Rp2.300.000
Baru: 3 malam, total Rp3.450.000
Objek asli tidak berubah? true
```
**Kaitan dengan materi:** Slide 32–34 (produk immutable; perubahan lewat salinan baru).
**Kesalahan umum:**
- Membuat `toBuilder()` di Builder, bukan di produk (tidak ada akses ke nilai produk).
- Lupa menyalin salah satu field opsional sehingga hasil salinan berbeda diam-diam.

## Latihan 4 – Paket siap pakai
**Ringkasan solusi:** `PaketReservasi.bulanMadu(tamu, checkIn)` adalah method static (peran Director) yang mengembalikan `ReservasiBuilder` asli yang sudah terisi: DELUXE, 2 malam, 2 tamu, sarapan, permintaan khusus `"Dekorasi bunga"`. Pemanggil tetap bisa menambah langkah sebelum `build()`, dan validasi tetap di `build()`.
**File dibuat / diubah:**

| File | Aksi |
| --- | --- |
| `kuncijawaban/latihan4/PaketReservasi.java` | baru (Director) |
| `kuncijawaban/latihan4/Latihan4Demo.java` | baru |

**Kode inti:**
```java
public class PaketReservasi {
    public static ReservasiBuilder bulanMadu(Tamu tamu, LocalDate checkIn) {
        return new ReservasiBuilder(tamu, TipeKamar.DELUXE, checkIn)
                .jumlahMalam(2)
                .jumlahTamu(2)
                .denganSarapan()
                .permintaanKhusus("Dekorasi bunga");
    }
}
```
**Output:**
```
Reservasi Rina: DELUXE, 2 malam, 2 tamu, sarapan ya, extra bed tidak, total Rp2.000.000, catatan: Dekorasi bunga
Reservasi Rina: DELUXE, 3 malam, 2 tamu, sarapan ya, extra bed tidak, total Rp3.000.000, catatan: Dekorasi bunga
```
**Kaitan dengan materi:** Slide 34 (Director), slide 40 (jangan menambah setter; object selesai tetap immutable).
**Kesalahan umum:**
- Mengembalikan `Reservasi` langsung (maka pemanggil tidak bisa mengubah opsi lagi).
- Menyalin seluruh `Reservasi` ke package latihan padahal cukup memakai yang asli.
