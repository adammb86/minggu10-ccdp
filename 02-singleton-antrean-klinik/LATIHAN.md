# Latihan – Antrean Klinik (Singleton)

> Kerjakan dulu sebelum membuka KUNCI_JAWABAN.md.
> Tempat mengerjakan: buat package `latihan.latihanN` di `src/`.

## Latihan 1 – Reset harian (⭐)
**Pattern:** Singleton
**Tujuan:** Mengubah state singleton memakai parameter tanpa menambah objek baru.
**Soal:** Nomor antrean di klinik harus mulai lagi dari 001 setiap ganti hari. Ubah `ambilNomor` menjadi `ambilNomor(LocalDate hari)`: jika tanggal berbeda dari yang sebelumnya, reset nomor ke 0 lalu tambahkan.
**Batasan:** Tetap satu Singleton; jangan menambah `reset()` publik.
**Petunjuk:**
1. Salin `after.PenomoranAntrean` ke package `latihan.latihan1`, tambah field `LocalDate tanggalTerakhir`.
2. Demo: panggil dua kali dengan tanggal 2026-12-21, sekali dengan 2026-12-22.
**Output yang diharapkan:**
```
2026-12-21: A-001, A-002
2026-12-22: A-001
```

## Latihan 2 – Banyak poli (⭐⭐)
**Pattern:** Singleton
**Tujuan:** Satu objek singleton menyimpan beberapa penghitung yang saling terpisah.
**Soal:** Klinik punya dua poli: `UMUM` memakai prefix `A` dan `GIGI` memakai prefix `B`, masing-masing dengan nomor sendiri, tetapi tetap **satu** objek penomoran. Buat `ambilNomor(String poli)` yang memakai prefix sesuai poli.
**Batasan:** Hanya satu instance; poli yang tidak dikenal dilempar sebagai `IllegalArgumentException` dengan pesan `"poli tidak dikenal: " + poli`.
**Petunjuk:**
1. Simpan mapping poli -> prefix dan setiap poli punya counter sendiri (`Map<String, AtomicInteger>`).
2. Demo: UMUM dua kali, GIGI sekali.
**Output yang diharapkan:**
```
UMUM: A-001, A-002
GIGI: B-001
```

## Latihan 3 – Eksperimen thread safety (⭐⭐)
**Pattern:** Singleton (thread safety)
**Tujuan:** Membedakan "instance aman" dan "state aman".
**Soal:** Salin `after.PenomoranAntrean` menjadi `PenomoranTanpaSync` dan **hapus** `synchronized` dari `ambilNomor()` (tulis isinya sebagai `int n = nomor; Thread.yield(); nomor = n + 1;` agar race mudah terlihat). Jalankan skenario 5 loket x 20 pasien sebanyak 5 kali, catat jumlah nomor unik tiap percobaan, lalu jelaskan perbedaan "instance aman" dan "state aman".
**Batasan:** Jangan mengubah class materi; kerjakan di package `latihan.latihan3`.
**Petunjuk:** Salin pola `ConcurrencyDemo` dan ulangi 5 kali; bandingkan hasilnya dengan `after.PenomoranAntrean`.
**Output yang diharapkan:** 5 baris `Percobaan N: 100 nomor, <jumlah> unik` (jumlahnya bisa berbeda-beda tiap run), lalu satu baris penutup:
```
Percobaan 1: 100 nomor, 97 unik
...
Tanpa synchronized, jumlah unik bisa kurang dari 100 dan berbeda setiap kali dijalankan.
```
(Jumlah unik di output tidak harus persis 97.)

## Latihan 4 – Singleton yang bisa diuji (⭐⭐⭐)
**Pattern:** Singleton vs Dependency Injection
**Tujuan:** Membuat kode yang memakai singleton tetap bisa diuji dengan data palsu.
**Soal:** `PapanDisplay` sekarang membaca langsung dari Singleton, sehingga sulit diuji. Buat interface `SumberNomor { String nomorTerakhir(); }`, jadikan `PapanDisplay` menerima `SumberNomor` lewat constructor, dan buktikan dengan `FakeSumberNomor` yang mengembalikan `TEST-999` tanpa menyentuh state Singleton asli.
**Batasan:** State Singleton asli tidak boleh berubah oleh pengujian.
**Petunjuk:**
1. Salin `after.PenomoranAntrean` dan buat ia `implements SumberNomor`.
2. Demo: tampilkan dengan `FakeSumberNomor`, lalu tampilkan nomor terakhir Singleton asli.
**Output yang diharapkan:**
```
Display: TEST-999
Singleton asli: nomor terakhir belum ada
```
