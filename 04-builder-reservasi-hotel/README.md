# Builder – Reservasi Hotel

Builder adalah pattern yang membangun objek rumit selangkah demi selangkah, lalu membuat objek akhir lewat `build()`. Domain: reservasi kamar hotel dengan beberapa nilai wajib, banyak nilai opsional, dan validasi sebelum objek dibuat.

## Posisi di Alur Belajar

Tahap 8–10 pada Alur Belajar Minggu 10 (lihat [../README.md](../README.md)). Kerjakan setelah mengikuti kasus Builder di slide lewat Proyek 1.

## Masalah (Before)

Constructor 9 argumen dengan boolean yang mudah tertukar, tanpa validasi:

```java
public class Reservasi {
    public Reservasi(Tamu tamu, TipeKamar tipeKamar, LocalDate checkIn, int jumlahMalam,
                     int jumlahTamu, boolean sarapan, boolean extraBed,
                     String permintaanKhusus, String kodeVoucher) {
        // tanpa validasi, total dihitung dari argumen mentah
    }
}

// pemanggil sengaja tertukar: sarapan=false, extraBed=true
new Reservasi(sinta, TipeKamar.DELUXE, LocalDate.now().plusDays(3), 2, 1, false, true, "", null)
```

Output `before.BeforeDemo`:

```text
Diinginkan: sarapan ya, extra bed tidak
Reservasi Sinta: DELUXE, 2 malam, 1 tamu, sarapan tidak, extra bed ya, total Rp2.000.000
Ups: argumen sarapan dan extraBed tertukar, tetapi tetap compile.
```

## Solusi (After)

```java
Reservasi r = new ReservasiBuilder(sinta, TipeKamar.DELUXE, LocalDate.now().plusDays(3))
        .jumlahMalam(2)
        .jumlahTamu(3)
        .denganExtraBed()
        .denganSarapan()
        .permintaanKhusus("Kamar lantai atas")
        .build();
```

Output `builder.BuilderDemo`:

```text
Reservasi Sinta: DELUXE, 2 malam, 3 tamu, sarapan ya, extra bed ya, total Rp2.300.000, catatan: Kamar lantai atas
Ditolak: jumlahMalam harus lebih dari 0
Ditolak: jumlah tamu 4 melebihi kapasitas DELUXE (2 + 1 extra bed)
Ditolak: kode voucher harus diawali HTL-
```

## Sebelum vs sesudah untuk setiap argumen

| Nilai | Constructor biasa | Builder |
| --- | --- | --- |
| tamu, tipeKamar, checkIn | posisi argumen ke 1–3 | wajib di constructor Builder |
| 2 malam | argumen ke-4, tidak jelas artinya | `.jumlahMalam(2)` |
| 3 tamu | argumen ke-5 | `.jumlahTamu(3)` |
| sarapan ya | `true` tanpa keterangan | `.denganSarapan()` |
| extra bed ya | `true` tanpa keterangan | `.denganExtraBed()` |
| catatan | `""` atau posisi tetap diisi | `.permintaanKhusus("...")` atau dilewati |
| voucher | `null` | `.kodeVoucher("...")` atau dilewati |

Setiap nilai kini punya nama, nilai yang dilewati memakai default, dan `build()` memeriksa semuanya di satu tempat.

## Diagram Class

### Before (package `before`)

```mermaid
classDiagram
    class Tamu {
        -nama : String
        -telepon : String
        +Tamu(nama, telepon)
        +getNama() String
        +getTelepon() String
    }
    class TipeKamar {
        <<enum>>
        STANDARD
        DELUXE
        SUITE
        +getHargaPerMalam() long
        +getKapasitas() int
    }
    class Rupiah {
        +format(n: long)$ String
    }
    class Reservasi {
        -tamu : Tamu
        -tipeKamar : TipeKamar
        -checkIn : LocalDate
        -jumlahMalam : int
        -jumlahTamu : int
        -sarapan : boolean
        -extraBed : boolean
        -permintaanKhusus : String
        -kodeVoucher : String
        -total : long
        +Reservasi(tamu, tipeKamar, checkIn, jumlahMalam, jumlahTamu, sarapan, extraBed, permintaanKhusus, kodeVoucher)
        +getTotal() long
    }
    Reservasi --> Tamu
    Reservasi --> TipeKamar
    Reservasi ..> Rupiah
```

### Builder (package `builder`)

```mermaid
classDiagram
    class Tamu {
        -nama : String
        -telepon : String
        +Tamu(nama, telepon)
        +getNama() String
        +getTelepon() String
    }
    class TipeKamar {
        <<enum>>
        STANDARD
        DELUXE
        SUITE
        +getHargaPerMalam() long
        +getKapasitas() int
    }
    class Rupiah {
        +format(n: long)$ String
    }
    class Reservasi {
        -tamu : Tamu
        -tipeKamar : TipeKamar
        -checkIn : LocalDate
        -jumlahMalam : int
        -jumlahTamu : int
        -sarapan : boolean
        -extraBed : boolean
        -permintaanKhusus : String
        -kodeVoucher : String
        -total : long
        -Reservasi(tamu, tipeKamar, checkIn, jumlahMalam, jumlahTamu, sarapan, extraBed, permintaanKhusus, kodeVoucher, total)
        +getTotal() long
    }
    class ReservasiBuilder {
        -tamu : Tamu
        -tipeKamar : TipeKamar
        -checkIn : LocalDate
        -jumlahMalam : int
        -jumlahTamu : int
        -sarapan : boolean
        -extraBed : boolean
        -permintaanKhusus : String
        -kodeVoucher : String
        +ReservasiBuilder(tamu, tipeKamar, checkIn)
        +jumlahMalam(n) ReservasiBuilder
        +jumlahTamu(n) ReservasiBuilder
        +denganSarapan() ReservasiBuilder
        +denganExtraBed() ReservasiBuilder
        +permintaanKhusus(s) ReservasiBuilder
        +kodeVoucher(s) ReservasiBuilder
        +build() Reservasi
    }
    ReservasiBuilder ..> Reservasi : uses
    Reservasi --> Tamu
    Reservasi --> TipeKamar
    Reservasi ..> Rupiah
```

## Diagram Alur

```mermaid
flowchart TD
    A[new ReservasiBuilder sinta DELUXE checkIn] --> B[.jumlahMalam 2]
    B --> C[.jumlahTamu 3]
    C --> D[.denganExtraBed]
    D --> E[.denganSarapan]
    E --> F[.permintaanKhusus]
    F --> G[builder.build memvalidasi 4 aturan]
    G -->|lolos| H[new Reservasi dengan total dihitung]
    G -->|gagal| I[IllegalStateException pesan aturan]
```

## Pemetaan Komponen

| Peran pattern | Class |
| --- | --- |
| Product | `builder.Reservasi` |
| Builder | `builder.ReservasiBuilder` |
| Nilai wajib | `tamu`, `tipeKamar`, `checkIn` (constructor Builder) |
| Validasi | `build()` (4 aturan berurutan) |
| Director (latihan) | `kuncijawaban.latihan4.PaketReservasi` |

## Struktur Folder

```text
src/
├── Main.java
├── model/      Tamu, TipeKamar, Rupiah
├── before/     Reservasi, BeforeDemo
├── builder/    Reservasi, ReservasiBuilder, BuilderDemo
└── kuncijawaban/ latihan1..latihan4
```

## Urutan Pembuatan Class (Buat Ulang dari Nol)

### Persiapan

`File > New > Project...` -> Java -> Build system IntelliJ -> JDK 25 -> tentukan Location -> hapus centang *Add sample code* -> buat package `model`, `before`, `builder`.

### Langkah 2 – Model

**File:** `src/model/Tamu.java`, `TipeKamar.java`, `Rupiah.java`

**Kenapa sekarang:** data tamu, tipe kamar, dan format rupiah dipakai semua demo.

**Tulis:** `Tamu` dengan field `nama`, `telepon` + constructor + getter; `TipeKamar` enum dengan constructor `(hargaPerMalam, kapasitas)` (STANDARD 600000/2, DELUXE 900000/2, SUITE 1500000/4) + getter; `Rupiah` dengan `public static String format(long n) { return "Rp" + String.format(Locale.GERMANY, "%,d", n); }`.

**Cek:** `Rupiah.format(2300000L)` mencetak `Rp2.300.000`.

### Langkah 3 – before/Reservasi -> before/BeforeDemo

**File:** `src/before/*`

**Kenapa sekarang:** memperlihatkan constructor 9 argumen yang tertukar tapi tetap compile.

**Tulis:** `Reservasi` dengan constructor publik 9 argumen (urutan: tamu, tipeKamar, checkIn, jumlahMalam, jumlahTamu, sarapan, extraBed, permintaanKhusus, kodeVoucher), menghitung total di constructor, tanpa validasi, `toString()` sama dengan versi Builder. Demo mencetak `"Diinginkan: sarapan ya, extra bed tidak"`, lalu `new Reservasi(sinta, TipeKamar.DELUXE, LocalDate.now().plusDays(3), 2, 1, false, true, "", null)` (sengaja tertukar), lalu `"Ups: argumen sarapan dan extraBed tertukar, tetapi tetap compile."`.

**Cek:** output memperlihatkan `sarapan tidak, extra bed ya` padahal diinginkan kebalikannya.

### Langkah 4 – builder/Reservasi: produk

**File:** `src/builder/Reservasi.java`

**Kenapa sekarang:** produk untuk Builder di langkah berikutnya.

**Tulis:** field `private final` untuk 9 field + `long total`; constructor package-private `Reservasi(tamu, tipeKamar, checkIn, jumlahMalam, jumlahTamu, sarapan, extraBed, permintaanKhusus, kodeVoucher, total)`; getter semua field; `toString()` dengan format slide plus `", catatan: " + permintaanKhusus` hanya jika tidak kosong.

**Cek:** `new Reservasi(...)` di luar package `builder` -> compile error.

### Langkah 5 – ReservasiBuilder: field wajib + constructor, field opsional + default

**File:** `src/builder/ReservasiBuilder.java` (class terpisah, relasi uses ke `Reservasi`)

**Kenapa sekarang:** nilai wajib di constructor builder; sisanya opsional dengan default.

**Tulis:** `public class ReservasiBuilder` dengan `private final Tamu tamu; private final TipeKamar tipeKamar; private final LocalDate checkIn;` (constructor 3 argumen), lalu `jumlahMalam = 1`, `jumlahTamu = 1`, `sarapan = false`, `extraBed = false`, `permintaanKhusus = ""`, `kodeVoucher = null`.

**Cek:** kompilasi tanpa error.

### Langkah 6 – ReservasiBuilder: 6 method opsional return this

**File:** `src/builder/ReservasiBuilder.java`

**Kenapa sekarang:** langkah bernama yang bisa dirantai.

**Tulis:** `jumlahMalam(int)`, `jumlahTamu(int)`, `denganSarapan()`, `denganExtraBed()`, `permintaanKhusus(String)`, `kodeVoucher(String)` — semuanya mengembalikan `this`.

**Cek:** pemanggilan bisa dirantai dengan titik.

### Langkah 7 – ReservasiBuilder.build(): 4 validasi berurutan + hitung total

**File:** `src/builder/ReservasiBuilder.java`

**Kenapa sekarang:** satu tempat pemeriksaan sebelum objek dibuat.

**Tulis:** berurutan:
1. `checkIn.isBefore(LocalDate.now())` -> `"tanggal check-in tidak boleh di masa lalu"`
2. `jumlahMalam <= 0` -> `"jumlahMalam harus lebih dari 0"`
3. `jumlahTamu > kapasitas + (extraBed ? 1 : 0)` -> `"jumlah tamu " + jumlahTamu + " melebihi kapasitas " + tipeKamar + " (" + kapasitas + (extraBed ? " + 1 extra bed" : "") + ")"`
4. `kodeVoucher != null && !kodeVoucher.startsWith("HTL-")` -> `"kode voucher harus diawali HTL-"`

Lalu `total = jumlahMalam * (harga + (extraBed ? 100000 : 0) + (sarapan ? jumlahTamu * 50000 : 0))` dan `return new Reservasi(tamu, tipeKamar, checkIn, jumlahMalam, jumlahTamu, sarapan, extraBed, permintaanKhusus, kodeVoucher, total);`.

**Cek:** setiap pelanggaran dilempar `IllegalStateException` dengan pesan tepat.

### Langkah 8 – builder/BuilderDemo

**File:** `src/builder/BuilderDemo.java`

**Kenapa sekarang:** 1 reservasi valid + 3 yang ditolak.

**Tulis:** reservasi valid seperti di Solusi; lalu 3 try/catch masing-masing mencetak `"Ditolak: " + e.getMessage()`: `.jumlahMalam(0)`; `.jumlahTamu(4).denganExtraBed()` pada DELUXE; `.kodeVoucher("DISKON10")`. Semua memakai sinta, DELUXE, `LocalDate.now().plusDays(3)`.

**Cek:** output sama dengan Contoh Output.

**Checkpoint:** validasi berada di satu tempat; produk immutable.

### Langkah 9 – Main

**File:** `src/Main.java`

**Kenapa sekarang:** merangkai semua demo.

**Tulis:** judul + demo berurutan: `=== Before ===`, `=== Builder ===`, dengan baris kosong setelah tiap demo.

**Cek:** Run -> semua demo tampil berurutan.

## Cara Menjalankan

**IntelliJ:** klik kanan class demo (mis. `builder.BuilderDemo`) > Run.

**Terminal:**

```bash
export JAVA_HOME="/Applications/IntelliJ IDEA.app/Contents/jbr/Contents/Home"
export PATH="$JAVA_HOME/bin:$PATH"
javac -d out $(find src -name "*.java")
java -cp out builder.BuilderDemo
java -cp out Main
```

## Contoh Output

`before.BeforeDemo`

```text
Diinginkan: sarapan ya, extra bed tidak
Reservasi Sinta: DELUXE, 2 malam, 1 tamu, sarapan tidak, extra bed ya, total Rp2.000.000
Ups: argumen sarapan dan extraBed tertukar, tetapi tetap compile.
```

`builder.BuilderDemo`

```text
Reservasi Sinta: DELUXE, 2 malam, 3 tamu, sarapan ya, extra bed ya, total Rp2.300.000, catatan: Kamar lantai atas
Ditolak: jumlahMalam harus lebih dari 0
Ditolak: jumlah tamu 4 melebihi kapasitas DELUXE (2 + 1 extra bed)
Ditolak: kode voucher harus diawali HTL-
```

## Checklist Pattern

Builder (slide 40):

- [x] Nilai wajib di constructor Builder -> `Builder(Tamu, TipeKamar, LocalDate)`
- [x] Nilai opsional method `return this` -> `jumlahMalam(...)`, `denganSarapan()`, dst.
- [x] `build()` memeriksa nilai -> 4 validasi berurutan
- [x] Constructor produk tidak public -> `Reservasi(...)` package-private, hanya `ReservasiBuilder` yang memakai
- [x] Produk tanpa setter setelah jadi

## Kelebihan & Biaya

Langkah bernama membuat pemanggilan terbaca seperti kalimat, nilai opsional bisa dilewati, pemeriksaan berjalan di satu tempat sebelum objek ada, dan produk bisa immutable (slide 34). Biaya: satu class Builder ekstra dan lebih banyak kode dibanding constructor biasa; setengah-jadi tidak akan pernah dipakai.

## Kapan Tidak Dipakai

Tidak sepadan untuk class dengan 2–3 parameter (slide 40): constructor biasa cukup. Jangan menambah setter demi kenyamanan setelah build — untuk mengubah salinan, gunakan `toBuilder()` seperti Latihan 3.

## Latihan

| No | Latihan | Tingkat | Tautan |
| --- | --- | --- | --- |
| 1 | Late checkout | ⭐ | [LATIHAN.md](LATIHAN.md) / [KUNCI_JAWABAN.md](KUNCI_JAWABAN.md) |
| 2 | Aturan baru (SUITE minimal 2 malam) | ⭐ | idem |
| 3 | Ubah reservasi tanpa setter | ⭐⭐ | idem |
| 4 | Paket siap pakai | ⭐⭐⭐ | idem |
