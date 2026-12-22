# Builder – Pesanan Pizza

Builder adalah creational pattern yang membangun objek rumit selangkah demi selangkah, lalu membuat objek akhir lewat `build()`. Domain: pemesanan pizza kustom dengan ukuran wajib, banyak pilihan opsional, dan validasi sebelum pesanan jadi.

## Posisi di Alur Belajar

Contoh tambahan setelah Tahap 9 (Builder) pada Alur Belajar Minggu 10 (lihat [../README.md](../README.md)). Proyek ini belum punya latihan; latihan Builder ada di proyek `01-ccdp-week10-creational` dan `04-builder-reservasi-hotel`.

## Masalah (Before)

Constructor 7 argumen dengan posisi yang mudah tertukar, tanpa validasi:

```java
public class Pizza {
    public Pizza(String pemesan, UkuranPizza ukuran, String rotiTepi, int jumlahTopping,
                 boolean extraKeju, String catatan, String kodePromo) {
        // tanpa validasi, total dihitung dari argumen mentah
    }
}

// pemanggil sengaja tertukar: ingin extra keju ya, topping tidak
new Pizza("Rina", UkuranPizza.BESAR, "reguler", 1, false, "", null)
```

Output `before.BeforeDemo`:

```
Diinginkan: extra keju ya, topping tidak
Pizza Rina: BESAR, roti reguler, 1 topping, extra keju tidak, total Rp132.000
Oops: argumen topping dan extraKeju tertukar, tetapi tetap compile.
```

## Solusi (After)

```java
Pizza p = new PizzaBuilder("Rina", UkuranPizza.BESAR)
        .rotiTepi("tipis")
        .jumlahTopping(3)
        .denganExtraKeju()
        .catatan("Tanpa bawang")
        .build();
```

Output `builder.BuilderDemo`:

```
Pizza Rina: BESAR, roti tipis, 3 topping, extra keju ya, total Rp166.000, catatan: Tanpa bawang
Ditolak: nama pemesan tidak boleh kosong
Ditolak: jumlahTopping maksimal 4
Ditolak: kode promo harus diawali PIZZA-
```

## Sebelum vs Sesudah untuk Setiap Pilihan

| Pilihan | Constructor biasa | Builder |
| --- | --- | --- |
| pemesan, ukuran | posisi argumen ke 1–2 | wajib di constructor Builder |
| roti tipis | argumen ke-3 | `.rotiTepi("tipis")` |
| 3 topping | angka tanpa keterangan | `.jumlahTopping(3)` |
| extra keju | `true` tanpa keterangan | `.denganExtraKeju()` |
| catatan | posisi ke-6 tetap diisi | `.catatan("...")` atau dilewati |
| kode promo | `null` | `.kodePromo("...")` atau dilewati |
| validasi | tidak ada | 4 aturan berurutan di `build()` |

Setiap nilai kini punya nama, nilai yang dilewati memakai default, dan `build()` memeriksa semuanya di satu tempat.

## Diagram Class

### Before (package `before`)

```mermaid
classDiagram
    class UkuranPizza {
        <<enum>>
        KECIL
        SEDANG
        BESAR
        +getHarga() long
    }
    class Rupiah {
        +format(n: long)$ String
    }
    class Pizza {
        -pemesan : String
        -ukuran : UkuranPizza
        -rotiTepi : String
        -jumlahTopping : int
        -extraKeju : boolean
        -catatan : String
        -kodePromo : String
        -total : long
        +Pizza(pemesan, ukuran, rotiTepi, jumlahTopping, extraKeju, catatan, kodePromo)
        +getTotal() long
    }
    Pizza --> UkuranPizza
    Pizza ..> Rupiah
```

### Builder (package `builder`)

```mermaid
classDiagram
    class UkuranPizza {
        <<enum>>
        KECIL
        SEDANG
        BESAR
        +getHarga() long
    }
    class Rupiah {
        +format(n: long)$ String
    }
    class Pizza {
        -pemesan : String
        -ukuran : UkuranPizza
        -rotiTepi : String
        -jumlahTopping : int
        -extraKeju : boolean
        -catatan : String
        -kodePromo : String
        -total : long
        -Pizza(pemesan, ukuran, rotiTepi, jumlahTopping, extraKeju, catatan, kodePromo, total)
        +getPemesan() String
        +getUkuran() UkuranPizza
        +getRotiTepi() String
        +getJumlahTopping() int
        +isExtraKeju() boolean
        +getCatatan() String
        +getKodePromo() String
        +getTotal() long
    }
    class PizzaBuilder {
        -pemesan : String
        -ukuran : UkuranPizza
        -rotiTepi : String
        -jumlahTopping : int
        -extraKeju : boolean
        -catatan : String
        -kodePromo : String
        +PizzaBuilder(pemesan, ukuran)
        +rotiTepi(s) PizzaBuilder
        +jumlahTopping(n) PizzaBuilder
        +denganExtraKeju() PizzaBuilder
        +catatan(s) PizzaBuilder
        +kodePromo(s) PizzaBuilder
        +build() Pizza
    }
    PizzaBuilder ..> Pizza : uses
    Pizza --> UkuranPizza
    Pizza ..> Rupiah
```

## Diagram Alur

```mermaid
flowchart TD
    A[new PizzaBuilder Rina BESAR] --> B[.rotiTepi tipis]
    B --> C[.jumlahTopping 3]
    C --> D[.denganExtraKeju]
    D --> E[.catatan Tanpa bawang]
    E --> F[builder.build memvalidasi 4 aturan]
    F -->|lolos| G[new Pizza dengan total dihitung]
    F -->|gagal| H[IllegalStateException pesan aturan]
```

## Pemetaan Komponen

| Peran pattern | Class |
| --- | --- |
| Product | `builder.Pizza` |
| Builder | `builder.PizzaBuilder` |
| Nilai wajib | `pemesan`, `ukuran` (constructor Builder) |
| Validasi | `build()` (4 aturan berurutan) |

## Struktur Folder

```
src/
├── Main.java
├── model/      UkuranPizza, Rupiah
├── before/     Pizza, BeforeDemo
└── builder/    Pizza, PizzaBuilder, BuilderDemo
```

## Urutan Pembuatan Class (Buat Ulang dari Nol)

### Persiapan

`File > New > Project...` -> Java -> Build system IntelliJ -> JDK 25 -> tentukan Location -> hapus centang *Add sample code* -> buat package `model`, `before`, `builder`.

### Langkah 2 – UkuranPizza + Rupiah

**File:** `src/model/UkuranPizza.java`, `Rupiah.java`

**Kenapa sekarang:** ukuran menentukan harga dasar; `Rupiah` memformat total.

**Tulis:**

```java
package model;

public enum UkuranPizza {
    KECIL(50000),
    SEDANG(80000),
    BESAR(120000);

    private final long harga;

    UkuranPizza(long harga) {
        this.harga = harga;
    }

    public long getHarga() {
        return harga;
    }
}
```

```java
package model;

import java.util.Locale;

public class Rupiah {
    public static String format(long n) {
        return "Rp" + String.format(Locale.GERMANY, "%,d", n);
    }
}
```

**Cek:** `Rupiah.format(166000L)` mencetak `Rp166.000`.

### Langkah 3 – before/Pizza -> before/BeforeDemo

**File:** `src/before/*`

**Kenapa sekarang:** memperlihatkan constructor 7 argumen yang tertukar tapi tetap compile.

**Tulis:** `Pizza` dengan constructor publik 7 argumen (urutan: pemesan, ukuran, rotiTepi, jumlahTopping, extraKeju, catatan, kodePromo), menghitung total di constructor, tanpa validasi, `toString()` sama dengan versi Builder. Demo mencetak `"Diinginkan: extra keju ya, topping tidak"`, lalu `new Pizza("Rina", UkuranPizza.BESAR, "reguler", 1, false, "", null)` (sengaja tertukar), lalu `"Oops: argumen topping dan extraKeju tertukar, tetapi tetap compile."`.

**Cek:** output memperlihatkan `1 topping, extra keju tidak` padahal diinginkan kebalikannya.

### Langkah 4 – builder/Pizza: produk

**File:** `src/builder/Pizza.java`

**Kenapa sekarang:** produk untuk Builder di langkah berikutnya.

**Tulis:** field `private final` untuk 7 field + `long total`; constructor package-private `Pizza(pemesan, ukuran, rotiTepi, jumlahTopping, extraKeju, catatan, kodePromo, total)`; getter semua field; `toString()` dengan format di atas plus `", catatan: " + catatan` hanya jika catatan tidak kosong.

**Cek:** `new Pizza(...)` di luar package `builder` -> compile error.

### Langkah 5 – PizzaBuilder: field wajib + constructor, field opsional + default

**File:** `src/builder/PizzaBuilder.java` (class terpisah, relasi uses ke `Pizza`)

**Kenapa sekarang:** nilai wajib di constructor builder; sisanya opsional dengan default.

**Tulis:** `public class PizzaBuilder` dengan `private final String pemesan; private final UkuranPizza ukuran;` (constructor 2 argumen), lalu `rotiTepi = "reguler"`, `jumlahTopping = 0`, `extraKeju = false`, `catatan = ""`, `kodePromo = null`.

**Cek:** kompilasi tanpa error.

### Langkah 6 – PizzaBuilder: 5 method opsional return this

**File:** `src/builder/PizzaBuilder.java`

**Kenapa sekarang:** langkah bernama yang bisa dirantai.

**Tulis:** `rotiTepi(String)`, `jumlahTopping(int)`, `denganExtraKeju()`, `catatan(String)`, `kodePromo(String)` — semuanya mengembalikan `this`.

**Cek:** pemanggilan bisa dirantai dengan titik.

### Langkah 7 – PizzaBuilder.build(): 4 validasi berurutan + hitung total

**File:** `src/builder/PizzaBuilder.java`

**Kenapa sekarang:** satu tempat pemeriksaan sebelum objek dibuat.

**Tulis:** berurutan:

1. `pemesan == null || pemesan.isEmpty()` -> `"nama pemesan tidak boleh kosong"`
2. `jumlahTopping < 0` -> `"jumlahTopping tidak boleh negatif"`
3. `jumlahTopping > 4` -> `"jumlahTopping maksimal 4"`
4. `kodePromo != null && !kodePromo.startsWith("PIZZA-")` -> `"kode promo harus diawali PIZZA-"`

Lalu `total = ukuran.getHarga() + jumlahTopping * 12000 + (extraKeju ? 10000 : 0)` dan `return new Pizza(pemesan, ukuran, rotiTepi, jumlahTopping, extraKeju, catatan, kodePromo, total);`.

**Cek:** setiap pelanggaran dilempar `IllegalStateException` dengan pesan tepat.

### Langkah 8 – builder/BuilderDemo

**File:** `src/builder/BuilderDemo.java`

**Kenapa sekarang:** 1 pesanan valid + 3 yang ditolak.

**Tulis:** pesanan valid seperti di Solusi; lalu 3 try/catch masing-masing mencetak `"Ditolak: " + e.getMessage()`: `new PizzaBuilder("", BESAR)`; `.jumlahTopping(5)`; `.kodePromo("HEMAT")`. Semua memakai `"Rina"` dan `BESAR`.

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

```
Diinginkan: extra keju ya, topping tidak
Pizza Rina: BESAR, roti reguler, 1 topping, extra keju tidak, total Rp132.000
Oops: argumen topping dan extraKeju tertukar, tetapi tetap compile.
```

`builder.BuilderDemo`

```
Pizza Rina: BESAR, roti tipis, 3 topping, extra keju ya, total Rp166.000, catatan: Tanpa bawang
Ditolak: nama pemesan tidak boleh kosong
Ditolak: jumlahTopping maksimal 4
Ditolak: kode promo harus diawali PIZZA-
```

## Checklist Pattern

Builder (slide 40):

- [x] Nilai wajib di constructor Builder -> `Builder(String, UkuranPizza)`
- [x] Nilai opsional method `return this` -> `rotiTepi(...)`, `denganExtraKeju()`, dst.
- [x] `build()` memeriksa nilai -> 4 validasi berurutan
- [x] Constructor produk tidak public -> `Pizza(...)` package-private, hanya `PizzaBuilder` yang memakai
- [x] Produk tanpa setter setelah jadi

## Kelebihan & Biaya

Langkah bernama membuat pemesanan terbaca seperti kalimat, opsi yang dilewati memakai default, pemeriksaan berjalan di satu tempat sebelum objek ada, dan produk bisa immutable (slide 34). Biaya: satu class Builder ekstra dan lebih banyak kode dibanding constructor biasa.

## Kapan Tidak Dipakai

Tidak sepadan untuk class dengan 2–3 parameter (slide 40): constructor biasa cukup. Jangan menambah setter demi kenyamanan setelah build — produk selesai sebaiknya tetap immutable.

## Latihan

Belum ada latihan di proyek ini. Latihan Builder tersedia di proyek `01-ccdp-week10-creational` dan `04-builder-reservasi-hotel`.
