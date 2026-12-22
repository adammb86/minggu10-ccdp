# Singleton – Antrean Klinik

Singleton adalah pattern yang menjamin sebuah class hanya punya satu objek dan seluruh program memakai objek yang sama. Domain: klinik dengan beberapa loket pendaftaran dan satu papan display yang harus memakai satu penomoran antrean.

## Posisi di Alur Belajar
Tahap 3–4 pada Alur Belajar Minggu 10 (lihat [../README.md](../README.md)). Kerjakan setelah mengikuti kasus Singleton di slide lewat Proyek 1.

## Masalah (Before)
Setiap loket membuat penomoran sendiri, sehingga dua pasien bisa mendapat nomor yang sama:

```java
public class PenomoranAntrean {          // constructor public
    private int nomor = 0;
    public String ambilNomor() {
        nomor++;
        return String.format("A-%03d", nomor);
    }
}

public class LoketPendaftaran {
    private final PenomoranAntrean penomoran = new PenomoranAntrean();
}

public class PapanDisplay {
    private final PenomoranAntrean penomoran = new PenomoranAntrean();
}
```

Output `before.BeforeDemo`:

```
Loket A: Andi mendapat nomor A-001
Loket B: Budi mendapat nomor A-001
Loket A: Citra mendapat nomor A-002
Papan display: nomor terakhir belum ada
Bug: Andi dan Budi mendapat nomor yang sama!
```

## Solusi (After)
```java
public class PenomoranAntrean {
    private int nomor = 0;

    // (1) constructor private
    private PenomoranAntrean() { }

    // (2)(4) satu field static dalam Holder, dibuat saat pertama dipakai
    private static class Holder {
        static final PenomoranAntrean INSTANCE = new PenomoranAntrean();
    }

    // (3) satu pintu akses
    public static PenomoranAntrean getInstance() {
        return Holder.INSTANCE;
    }

    public synchronized String ambilNomor() {
        nomor++;
        return String.format("A-%03d", nomor);
    }
}
```

Output `after.AfterDemo`:

```
Loket A: Andi mendapat nomor A-001
Loket B: Budi mendapat nomor A-002
Loket A: Citra mendapat nomor A-003
Papan display: nomor terakhir A-003
Same object? true
```

## Diagram Class

### Before (package `before`)

```mermaid
classDiagram
    class Pasien {
        -nama : String
        +Pasien(nama: String)
        +getNama() String
    }
    class PenomoranAntrean {
        -nomor : int
        +ambilNomor() String
        +nomorTerakhir() String
    }
    class LoketPendaftaran {
        -nama : String
        -penomoran : PenomoranAntrean
        +LoketPendaftaran(nama: String)
        +daftar(p: Pasien) String
    }
    class PapanDisplay {
        -penomoran : PenomoranAntrean
        +tampilkan()
    }
    LoketPendaftaran ..> PenomoranAntrean
    PapanDisplay ..> PenomoranAntrean
    LoketPendaftaran ..> Pasien
```

### After (package `after`)

```mermaid
classDiagram
    class Pasien {
        -nama : String
        +Pasien(nama: String)
        +getNama() String
    }
    class PenomoranAntrean {
        -nomor : int
        -PenomoranAntrean()
        +getInstance()$ PenomoranAntrean
        +ambilNomor() String
        +nomorTerakhir() String
    }
    class LoketPendaftaran {
        -nama : String
        -penomoran : PenomoranAntrean
        +LoketPendaftaran(nama: String)
        +daftar(p: Pasien) String
    }
    class PapanDisplay {
        -penomoran : PenomoranAntrean
        +tampilkan()
    }
    LoketPendaftaran ..> PenomoranAntrean
    PapanDisplay ..> PenomoranAntrean
    LoketPendaftaran ..> Pasien
```

### Varian: enum (package `enumversion`)

```mermaid
classDiagram
    class PenomoranAntrean {
        <<enum>>
        INSTANCE
        -nomor : AtomicInteger
        +ambilNomor() String
    }
```

Package `injection/` berisi `PenomoranAntrean` (constructor public), `LoketPendaftaran(String, PenomoranAntrean)`, dan `PapanDisplay(PenomoranAntrean)` — objek dibuat di `main()` lalu dikirim lewat constructor (lihat `## Singleton vs Dependency Injection`).

## Diagram Alur
```mermaid
sequenceDiagram
    participant A as Loket A
    participant B as Loket B
    participant S as PenomoranAntrean (satu objek)
    participant P as PapanDisplay
    A->>S: ambilNomor() -> A-001
    B->>S: ambilNomor() -> A-002
    A->>S: ambilNomor() -> A-003
    P->>S: nomorTerakhir() -> A-003
```

## Pemetaan Komponen
| Peran pattern | Class |
| --- | --- |
| Singleton | `after.PenomoranAntrean` |
| Client | `after.LoketPendaftaran`, `after.PapanDisplay` |
| Versi thread-safety | `concurrency.ConcurrencyDemo` (Holder), `enumversion.PenomoranAntrean` (enum) |
| Alternatif non-Singleton | `injection.*` (satu objek dibuat di `main()` lalu dikirim) |

## Struktur Folder
```
src/
├── Main.java
├── model/        Pasien
├── before/       PenomoranAntrean, LoketPendaftaran, PapanDisplay, BeforeDemo
├── after/        PenomoranAntrean, LoketPendaftaran, PapanDisplay, AfterDemo
├── concurrency/  ConcurrencyDemo
├── enumversion/  PenomoranAntrean, EnumDemo
├── injection/    PenomoranAntrean, LoketPendaftaran, PapanDisplay, InjectionDemo
└── kuncijawaban/ latihan1..latihan4
```

## Singleton vs Dependency Injection
Classic Singleton menyembunyikan dependensi: `LoketPendaftaran` memakai `PenomoranAntrean.getInstance()` tanpa menyebutkannya di constructor. Akibatnya sulit diganti dengan objek palsu saat pengujian (slide 15). Package `injection/` menunjukkan alternatifnya: satu `new PenomoranAntrean()` dibuat di `main()` lalu dikirim lewat constructor ke loket A, loket B, dan papan display. Hasilnya sama, tetapi dependensinya terlihat dan mudah ditukar.

## Urutan Pembuatan Class (Buat Ulang dari Nol)
### Persiapan
`File > New > Project...` -> Java -> Build system IntelliJ -> JDK 25 -> tentukan Location -> hapus centang *Add sample code* -> buat package `model`, `before`, dst.

### Langkah 2 – Pasien
**File:** `src/model/Pasien.java`
**Kenapa sekarang:** semua demo butuh data pasien.
**Tulis:**
```java
package model;

public class Pasien {
    private String nama;

    public Pasien(String nama) {
        this.nama = nama;
    }

    public String getNama() {
        return nama;
    }
}
```
**Cek:** kompilasi tanpa error.

### Langkah 3 – Versi before
**File:** `src/before/PenomoranAntrean.java`, `LoketPendaftaran.java`, `PapanDisplay.java`, `BeforeDemo.java`
**Kenapa sekarang:** memperlihatkan bug nomor ganda.
**Tulis:** `PenomoranAntrean` dengan constructor public, `nomor++` di `ambilNomor()` dan `nomorTerakhir()` mengembalikan `"belum ada"` saat `nomor == 0`; lalu loket dan papan masing-masing `new PenomoranAntrean()`; demo mendaftarkan Andi (loket A), Budi (loket B), Citra (loket A), menampilkan papan, lalu mencetak bug jika `nA.equals(nB)`.
**Cek:** Run `BeforeDemo` -> Andi dan Budi sama-sama A-001, papan `belum ada`.

**Checkpoint:** bug nomor ganda terlihat.

### Langkah 4 – Singleton versi after
**File:** `src/after/PenomoranAntrean.java`
**Kenapa sekarang:** client di langkah 5 membutuhkan `getInstance()`.
**Tulis:** 4 langkah Singleton memakai Holder:
1. Constructor `private`
2. `private static class Holder { static final PenomoranAntrean INSTANCE = new PenomoranAntrean(); }`
3. `public static PenomoranAntrean getInstance()` mengembalikan `Holder.INSTANCE`
4. `ambilNomor()` dan `nomorTerakhir()` diberi `synchronized` (isi sama dengan before)

```java
package after;

public class PenomoranAntrean {
    private int nomor = 0;

    // (1) constructor private
    private PenomoranAntrean() { }

    // (2)(4) satu field static dalam Holder
    private static class Holder {
        static final PenomoranAntrean INSTANCE = new PenomoranAntrean();
    }

    // (3) satu pintu akses
    public static PenomoranAntrean getInstance() {
        return Holder.INSTANCE;
    }

    public synchronized String ambilNomor() {
        nomor++;
        return String.format("A-%03d", nomor);
    }

    public synchronized String nomorTerakhir() {
        if (nomor == 0) {
            return "belum ada";
        }
        return String.format("A-%03d", nomor);
    }
}
```
**Cek:** `new PenomoranAntrean()` di luar class -> compile error.

### Langkah 5 – Client after + AfterDemo
**File:** `src/after/LoketPendaftaran.java`, `PapanDisplay.java`, `AfterDemo.java`
**Kenapa sekarang:** client hanya boleh lewat `getInstance()`.
**Tulis:** field client menjadi `= PenomoranAntrean.getInstance();`; demo sama dengan BeforeDemo tanpa cek bug, ditambah baris `"Same object? " + (PenomoranAntrean.getInstance() == PenomoranAntrean.getInstance())`.
**Cek:** Run -> nomor berurutan A-001..A-003, papan A-003, `Same object? true`.

**Checkpoint:** semua client memakai objek yang sama.

### Langkah 6 – ConcurrencyDemo
**File:** `src/concurrency/ConcurrencyDemo.java`
**Kenapa sekarang:** membuktikan state aman untuk thread dengan Holder + synchronized.
**Tulis:** 5 thread, masing-masing memanggil `after.PenomoranAntrean.getInstance().ambilNomor()` 20 kali, hasil disimpan ke `Collections.synchronizedList(new ArrayList<>())`; start serentak dengan `CountDownLatch`; `join` semua; hitung unik dengan `new HashSet<>(list).size()`; cetak 3 baris (lihat Contoh Output).
**Cek:** Run -> `Nomor unik: 100`, `Nomor ganda: 0`.

### Langkah 7 – Enum version
**File:** `src/enumversion/PenomoranAntrean.java`, `EnumDemo.java`
**Kenapa sekarang:** varian Singleton dengan satu konstanta enum (slide 14).
**Tulis:**
```java
package enumversion;

import java.util.concurrent.atomic.AtomicInteger;

public enum PenomoranAntrean {
    INSTANCE;

    private final AtomicInteger nomor = new AtomicInteger();

    public String ambilNomor() {
        return String.format("A-%03d", nomor.incrementAndGet());
    }
}
```
Demo mencetak 3 kali `"Enum: " + PenomoranAntrean.INSTANCE.ambilNomor()`.
**Cek:** Run -> A-001, A-002, A-003.

### Langkah 8 – Injection
**File:** `src/injection/*`, `InjectionDemo.java`
**Kenapa sekarang:** alternatif Singleton: satu objek dibuat di main() dan dikirim (slide 15).
**Tulis:** `injection.PenomoranAntrean` adalah salinan `before.PenomoranAntrean` (constructor public); `LoketPendaftaran(String nama, PenomoranAntrean penomoran)` dan `PapanDisplay(PenomoranAntrean penomoran)` menerima objek lewat constructor; demo membuat satu `PenomoranAntrean` di `main()`, mengirimnya ke loket A, loket B, dan papan, lalu mencetak baris penutup `"Satu objek dibuat di main() lalu dikirim ke semua client"`.
**Cek:** hasil sama dengan AfterDemo; dependensi terlihat di constructor.

**Checkpoint:** hasil sama, tetapi tanpa state global.

### Langkah 9 – Main
**File:** `src/Main.java`
**Kenapa sekarang:** merangkai semua demo.
**Tulis:** judul + demo berurutan: `=== Before ===`, `=== After (Singleton) ===`, `=== Concurrency ===`, `=== Enum ===`, `=== Injection ===`, dengan baris kosong setelah tiap demo.
**Cek:** Run -> semua demo tampil berurutan.

## Cara Menjalankan
**IntelliJ:** klik kanan class demo (mis. `after.AfterDemo`) > Run.

**Terminal:**
```bash
export JAVA_HOME="/Applications/IntelliJ IDEA.app/Contents/jbr/Contents/Home"
export PATH="$JAVA_HOME/bin:$PATH"
javac -d out $(find src -name "*.java")
java -cp out after.AfterDemo
java -cp out Main
```

## Contoh Output
`before.BeforeDemo`
```
Loket A: Andi mendapat nomor A-001
Loket B: Budi mendapat nomor A-001
Loket A: Citra mendapat nomor A-002
Papan display: nomor terakhir belum ada
Bug: Andi dan Budi mendapat nomor yang sama!
```
`after.AfterDemo`
```
Loket A: Andi mendapat nomor A-001
Loket B: Budi mendapat nomor A-002
Loket A: Citra mendapat nomor A-003
Papan display: nomor terakhir A-003
Same object? true
```
`concurrency.ConcurrencyDemo`
```
5 loket x 20 pasien = 100 nomor
Nomor unik: 100
Nomor ganda: 0
```
`enumversion.EnumDemo`
```
Enum: A-001
Enum: A-002
Enum: A-003
```
`injection.InjectionDemo`
```
Loket A: Andi mendapat nomor A-001
Loket B: Budi mendapat nomor A-002
Loket A: Citra mendapat nomor A-003
Papan display: nomor terakhir A-003
Satu objek dibuat di main() lalu dikirim ke semua client
```

## Checklist Pattern
Singleton (slide 38):
- [x] Constructor private -> `private PenomoranAntrean()`
- [x] Tepat satu instance static -> `Holder.INSTANCE`
- [x] `getInstance()` satu-satunya jalan masuk
- [x] Thread-safe -> Holder + method `synchronized`
- [x] Tugas asli class tetap ada -> `ambilNomor()` / `nomorTerakhir()`

## Kelebihan & Biaya
Satu papan dan semua loket selalu membaca penghitung yang sama; objek dibuat saat pertama dipakai. Biaya (slide 15): state global tersembunyi di setiap client, urutan tes bisa saling memengaruhi, dan fake sulit ditukar — itulah mengapa package `injection/` ditambahkan sebagai perbandingan.

## Kapan Tidak Dipakai
Kalau tidak harus tepat satu: lebih baik satu objek di `main()` dan injeksi (slide 15). Perhatikan juga perbedaan "instance aman" dan "state aman": Holder menjamin satu objek, tetapi field yang diubah banyak thread tetap butuh `synchronized` atau `AtomicInteger` (lihat Latihan 3).

## Latihan
| No | Latihan | Tingkat | Tautan |
| --- | --- | --- | --- |
| 1 | Reset harian | ⭐ | [LATIHAN.md](LATIHAN.md) / [KUNCI_JAWABAN.md](KUNCI_JAWABAN.md) |
| 2 | Banyak poli | ⭐⭐ | idem |
| 3 | Eksperimen thread safety | ⭐⭐ | idem |
| 4 | Singleton yang bisa diuji | ⭐⭐⭐ | idem |
