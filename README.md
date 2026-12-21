# Creational Design Patterns – CCDP Minggu 10

Repository ini berisi contoh lengkap tiga creational design patterns untuk materi Minggu 10 mata kuliah CCDP: **Singleton**, **Factory Method**, dan **Builder**. Setiap pattern ditampilkan dalam dua wujud: contoh sesuai slide (kasus perpustakaan) dan satu proyek terpisah dengan domain lain (klinik, toko online, hotel). Setiap proyek dilengkapi latihan dan kunci jawaban.

## Tujuan Belajar

Setelah Minggu 10, mahasiswa mampu:

1. Menjelaskan kenapa pembuatan objek adalah bagian yang paling sering berubah dalam sistem.
2. Mengenali masalah yang dijawab oleh Singleton, Factory Method, dan Builder.
3. Membuat ketiga pattern tersebut di Java.
4. Memeriksa implementasi dengan checklist masing-masing pattern.
5. Menilai kapan sebuah pattern berlebihan dan tidak perlu dipakai.

## Prasyarat

Class & object, `static`, interface, abstract class & inheritance, nested class, exception, dan dasar thread.

## Kebutuhan

- JDK 25 (Temurin) dan IntelliJ IDEA. Cara mengunduh JDK: `File > Project Structure > SDKs > + > Download JDK`.
- Java language level 17 untuk semua proyek.

## Daftar Proyek

| No | Folder | Pattern | Domain | Latihan |
| --- | --- | --- | --- | --- |
| 1 | [01-ccdp-week10-creational](01-ccdp-week10-creational/README.md) | Singleton, Factory Method, Builder | Perpustakaan (sesuai slide) | [LATIHAN.md](01-ccdp-week10-creational/LATIHAN.md) |
| 2 | [02-singleton-antrean-klinik](02-singleton-antrean-klinik/README.md) | Singleton | Klinik (antrean) | [LATIHAN.md](02-singleton-antrean-klinik/LATIHAN.md) |
| 3 | [03-factorymethod-pembayaran](03-factorymethod-pembayaran/README.md) | Factory Method | Toko online (pembayaran) | [LATIHAN.md](03-factorymethod-pembayaran/LATIHAN.md) |
| 4 | [04-builder-reservasi-hotel](04-builder-reservasi-hotel/README.md) | Builder | Hotel (reservasi) | [LATIHAN.md](04-builder-reservasi-hotel/LATIHAN.md) |
| 5 | [05-singleton-logger-aplikasi](05-singleton-logger-aplikasi/README.md) | Singleton | Aplikasi (logger) | - (belum ada) |
| 6 | [06-factorymethod-ekspedisi-kurir](06-factorymethod-ekspedisi-kurir/README.md) | Factory Method | Ekspedisi (kurir) | - (belum ada) |
| 7 | [07-builder-pizza-pesanan](07-builder-pizza-pesanan/README.md) | Builder | Restoran (pizza) | - (belum ada) |

Proyek 05–07 adalah contoh tambahan per pattern tanpa latihan, untuk memperluas contoh setelah memahami proyek sesuai slide.

## Alur Belajar Minggu 10

| Tahap | Materi (slide) | Yang dibuka / dikerjakan | Selesai jika... | Estimasi |
| --- | --- | --- | --- | --- |
| 0. Persiapan | – | Pasang JDK 25, clone, buka `01-ccdp-week10-creational`, Run `Main` | Semua demo tampil tanpa error | 15 menit |
| 1. Masalah pembuatan objek | 1–3 | Baca slide; lihat package `before` di Proyek 1 | Bisa menyebut 3 masalah: salinan ganda, caller membuat class asli, constructor terlalu panjang | 10 menit |
| 2. Singleton (kasus slide) | 4–15 | Proyek 1: `singleton/before` -> `after` -> `cookies` -> `threadsafety` | Output slide 7 & 8 muncul; bisa menjelaskan 4 langkah dan 3 cara thread-safe | 40 menit |
| 3. Singleton (kasus lain) | 4–15 | Proyek 2: ikuti urutan pembuatan class | BeforeDemo menampilkan nomor ganda, AfterDemo tidak | 40 menit |
| 4. Latihan Singleton | – | Proyek 1 latihan 1–2, Proyek 2 latihan 1–4, lalu cocokkan dengan kunci | Semua output sesuai | 60 menit |
| 5. Factory Method (kasus slide) | 16–26 | Proyek 1: `factorymethod/before` -> `simplefactory` -> `Reminder` -> `TelegramReminder` | Bisa menjelaskan beda Simple Factory dan Factory Method | 40 menit |
| 6. Factory Method (kasus lain) | 16–26 | Proyek 3: ikuti urutan pembuatan class | QRIS ditambahkan tanpa mengedit class lama | 40 menit |
| 7. Latihan Factory Method | – | Proyek 1 latihan 3 & 5, Proyek 3 latihan 1–4, lalu cocokkan dengan kunci | Semua output sesuai | 60 menit |
| 8. Builder (kasus slide) | 27–34 | Proyek 1: `builder/before` -> `builder` | Output slide 33 muncul; bisa menunjukkan 5 ciri Builder | 30 menit |
| 9. Builder (kasus lain) | 27–34 | Proyek 4: ikuti urutan pembuatan class | 1 reservasi valid, 3 ditolak | 30 menit |
| 10. Latihan Builder | – | Proyek 1 latihan 4, Proyek 4 latihan 1–4, lalu cocokkan dengan kunci | Semua output sesuai | 60 menit |
| 11. Rangkuman & checklist | 35–42 | Baca tabel slide 42; periksa kode latihan sendiri dengan checklist slide 38–40 | Bisa menjawab: "harus tepat satu?", "siapa yang memilih class?", "sulit dibuat dalam satu panggilan?" | 20 menit |

*Tahap 2–4, 5–7, dan 8–10 boleh dikerjakan di hari yang berbeda.*

*Proyek 05–07 adalah contoh tambahan per pattern tanpa latihan: baca 05 setelah tahap 2 (Singleton), 06 setelah tahap 6 (Factory Method), dan 07 setelah tahap 9 (Builder).*

```mermaid
flowchart LR
    T0[0 Persiapan] --> T1[1 Masalah]
    T1 --> T2[2-4 Singleton]
    T2 --> T5[5-7 Factory Method]
    T5 --> T8[8-10 Builder]
    T8 --> T11[11 Rangkuman]
```

## Cara Clone & Membuka

```bash
git clone https://github.com/adammb86/minggu10-ccdp.git
```

Buka dengan `File > Open` dan pilih **folder proyek** (mis. `01-ccdp-week10-creational`), bukan folder root. Jika muncul "Project JDK is not defined", klik *Setup SDK* dan pilih JDK 25.

## Cara Memakai Latihan

1. Buka `LATIHAN.md` di folder proyek.
2. Kerjakan di package `latihan.latihanN` yang kamu buat sendiri di `src/`.
3. Bandingkan output-mu dengan "Output yang diharapkan".
4. Setelah mencoba, buka `KUNCI_JAWABAN.md` dan bandingkan juga dengan kode di `src/kuncijawaban/latihanN/`.

## Pattern Mana yang Dipakai Kapan?

| | Singleton | Factory Method | Builder |
| --- | --- | --- | --- |
| Pertanyaan | Harus tepat satu? | Siapa yang memilih class? | Sulit dibuat dalam satu panggilan? |
| Gunakan saat | Satu sumber daya bersama: config atau connection pool | Caller tidak boleh tahu class asli, dan tipe bervariasi per subclass | Banyak nilai opsional, atau ada pemeriksaan sebelum objek boleh ada |
| Waspadai | State global tersembunyi membuat tes tergantung urutan | Satu subclass per produk; lewati jika hanya satu tipe | Satu class ekstra; percuma untuk 2–3 parameter |

## Struktur Repository

```
minggu10-ccdp/
├── README.md
├── PLAN.md
├── 01-ccdp-week10-creational/
│   ├── README.md
│   ├── LATIHAN.md
│   ├── KUNCI_JAWABAN.md
│   └── src/ ...
├── 02-singleton-antrean-klinik/
├── 03-factorymethod-pembayaran/
├── 04-builder-reservasi-hotel/
├── 05-singleton-logger-aplikasi/          # contoh tambahan, tanpa latihan
├── 06-factorymethod-ekspedisi-kurir/
└── 07-builder-pizza-pesanan/
```

## Kredit

Materi oleh Adam Mukharil Bachtiar.

---

## Mengubah Repository Ini

```bash
git add <file>
git commit -m "fix: <pesan>"
git push
```

Untuk perubahan besar: `git switch -c feature/<nama>`, lalu buat Pull Request.
