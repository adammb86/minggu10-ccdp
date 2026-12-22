# Latihan – Reservasi Hotel (Builder)

> Kerjakan dulu sebelum membuka KUNCI_JAWABAN.md.
> Tempat mengerjakan: buat package `latihan.latihanN` di `src/`.

## Latihan 1 – Late checkout (⭐)
**Pattern:** Builder
**Tujuan:** Menambah opsi baru pada builder tanpa merusak pemanggil lama.
**Soal:** Tambahkan opsi `.lateCheckout()`: biaya tambahan Rp150.000 sekali bayar. Jika dipakai, total bertambah Rp150.000 dan `toString()` menampilkan bagian baru setelah extra bed.
**Batasan:** Kerjakan pada salinan `builder.Reservasi` dan `builder.ReservasiBuilder` di package `latihan.latihan1`; produk tetap tanpa setter, validasi tetap di `build()`.
**Petunjuk:**
1. Tambah field `lateCheckout` (default false) di builder dan produk, method `.lateCheckout()`.
2. `toString()` menyisipkan `", late checkout " + (lateCheckout ? "ya" : "tidak")` setelah bagian extra bed.
**Output yang diharapkan:**
```
Reservasi Sinta: DELUXE, 2 malam, 3 tamu, sarapan ya, extra bed ya, late checkout ya, total Rp2.450.000, catatan: Kamar lantai atas
```

## Latihan 2 – Aturan baru (⭐)
**Pattern:** Builder
**Tujuan:** Menambah aturan validasi baru di satu tempat.
**Soal:** Kamar SUITE minimal 2 malam. Tambahkan validasi di `build()` (salinan `builder.Reservasi` dan `builder.ReservasiBuilder` di package `latihan.latihan2`): jika `tipeKamar == TipeKamar.SUITE && jumlahMalam < 2`, lempar `IllegalStateException("SUITE minimal 2 malam")`.
**Batasan:** Validasi hanya di `build()`, tidak di method opsional.
**Petunjuk:** Letakkan validasi setelah aturan `jumlahMalam`. Demo: SUITE 1 malam ditolak, SUITE 2 malam 2 tamu valid.
**Output yang diharapkan:**
```
Ditolak: SUITE minimal 2 malam
Reservasi Sinta: SUITE, 2 malam, 2 tamu, sarapan tidak, extra bed tidak, total Rp3.000.000
```

## Latihan 3 – Ubah reservasi tanpa setter (⭐⭐)
**Pattern:** Builder
**Tujuan:** Membuat salinan termodifikasi tanpa mengubah objek asli.
**Soal:** Objek Reservasi selesai tidak punya setter. Tambahkan method `toBuilder()` (pada salinan `builder.Reservasi` dan `builder.ReservasiBuilder` di package `latihan.latihan3`) yang mengembalikan `ReservasiBuilder` berisi semua nilai reservasi tersebut, sehingga bisa disalin lalu diubah.
**Batasan:** Objek asli tidak boleh berubah; tidak boleh menambah setter.
**Petunjuk:** `toBuilder()` membuat `new ReservasiBuilder(tamu, tipeKamar, checkIn)` lalu menyalin semua field opsional lewat method builder publik. Demo: bangun reservasi seperti `BuilderDemo`, lalu `asli.toBuilder().jumlahMalam(3).build()`.
**Output yang diharapkan:**
```
Asli: 2 malam, total Rp2.300.000
Baru: 3 malam, total Rp3.450.000
Objek asli tidak berubah? true
```

## Latihan 4 – Paket siap pakai (⭐⭐⭐)
**Pattern:** Builder (+ Director)
**Tujuan:** Menyiapkan builder yang sudah terisi sebagian (peran Director).
**Soal:** Buat `PaketReservasi.bulanMadu(tamu, checkIn)` yang mengembalikan `ReservasiBuilder` berisi DELUXE, 2 malam, 2 tamu, sarapan, dan permintaan khusus `"Dekorasi bunga"`. Pemanggil masih bisa menambah atau mengubah opsi sebelum `build()`.
**Batasan:** Pakai `builder.Reservasi` dan `builder.ReservasiBuilder` asli (tanpa salinan); validasi tetap di `build()`.
**Petunjuk:** Method static menghasilkan Builder yang sudah memanggil beberapa langkah. Demo dengan tamu Rina: pakai paket apa adanya, lalu paket + `.jumlahMalam(3)`.
**Output yang diharapkan:**
```
Reservasi Rina: DELUXE, 2 malam, 2 tamu, sarapan ya, extra bed tidak, total Rp2.000.000, catatan: Dekorasi bunga
Reservasi Rina: DELUXE, 3 malam, 2 tamu, sarapan ya, extra bed tidak, total Rp3.000.000, catatan: Dekorasi bunga
```
