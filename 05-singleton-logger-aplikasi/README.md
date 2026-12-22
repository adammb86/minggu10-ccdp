# Singleton – Logger Aplikasi

Singleton adalah creational pattern yang menjamin sebuah class hanya punya satu objek dan seluruh program memakai objek yang sama. Domain: aplikasi dengan beberapa modul (auth, order) yang menulis log; riwayat log harus terkumpul di satu tempat.

## Posisi di Alur Belajar

Contoh tambahan setelah Tahap 2 (Singleton) pada Alur Belajar Minggu 10 (lihat [../README.md](../README.md)). Proyek ini belum punya latihan; latihan Singleton ada di proyek `01-ccdp-week10-creational` dan `02-singleton-antrean-klinik`.

## Masalah (Before)

Setiap modul membuat `Logger` sendiri, sehingga riwayat log terpecah dan tidak ada satu tempat yang tahu semua kejadian:

```java
public class Logger {                       // constructor public
    private List<String> baris = new ArrayList<>();

    public void tambah(String isi) {
        baris.add(isi);
        System.out.println("[LOG] " + isi);
    }

    public void cetakSemua() {
        System.out.println("Total baris log: " + baris.size());
    }
}

public class AuthService {
    private final Logger logger = new Logger();   // salinan sendiri
}

public class OrderService {
    private final Logger logger = new Logger();   // salinan lain
}
```

Output `before.BeforeDemo`:

```
[LOG] auth: user budi login
[LOG] order: pesanan INV-001 dibuat
Total baris log: 0
```

`Logger` yang dicetak di akhir adalah objek baru yang tidak pernah dipakai mencatat apa pun.

## Solusi (After)

```java
public class Logger {
    private List<String> baris = new ArrayList<>();

    // (1) constructor private
    private Logger() { }

    // (2) satu field static
    private static Logger instance;

    // (3) satu pintu akses
    public static Logger getInstance() {
        // (4) dibuat saat pertama dipakai
        if (instance == null) instance = new Logger();
        return instance;
    }

    public void tambah(String isi) {
        baris.add(isi);
        System.out.println("[LOG] " + isi);
    }

    public void cetakSemua() {
        System.out.println("Total baris log: " + baris.size());
    }
}

// client memakai objek yang sama
public class AuthService {
    private final Logger logger = Logger.getInstance();
}
```

Output `after.AfterDemo`:

```
[LOG] auth: user budi login
[LOG] order: pesanan INV-001 dibuat
Total baris log: 2
Same object? true
```

## Log Terpecah vs Terpusat

| Aspek | Before (Logger per modul) | After (satu Logger) |
| --- | --- | --- |
| Jumlah objek Logger | satu per modul | tepat satu |
| Riwayat log | terpecah di tiap objek | terkumpul di satu objek |
| `cetakSemua()` | hanya melihat baris milik sendiri (`0`) | melihat seluruh kejadian (`2`) |
| Penambahan modul baru | modul itu menambah salinan lagi | modul itu menulis ke Logger yang sama |

## Diagram Class

### Before (package `before`)

```mermaid
classDiagram
    class Logger {
        -baris : List~String, String~
        +tambah(isi: String)
        +cetakSemua()
    }
    class AuthService {
        -logger : Logger
        +login(user: String)
    }
    class OrderService {
        -logger : Logger
        +buatPesanan(id: String)
    }
    AuthService ..> Logger
    OrderService ..> Logger
```

### After (package `after`)

```mermaid
classDiagram
    class Logger {
        -baris : List~String, String~
        -instance$ Logger
        -Logger()
        +getInstance()$ Logger
        +tambah(isi: String)
        +cetakSemua()
    }
    class AuthService {
        -logger : Logger
        +login(user: String)
    }
    class OrderService {
        -logger : Logger
        +buatPesanan(id: String)
    }
    AuthService ..> Logger
    OrderService ..> Logger
```

### Varian thread-safe & enum

```mermaid
classDiagram
    class SyncLogger {
        -baris : List~String, String~
        -SyncLogger()
        +getInstance()$ SyncLogger
        +tambah(isi: String)
        +cetakSemua()
    }
    class EnumLogger {
        <<enum>>
        INSTANCE
        -baris : List~String, String~
        +tambah(isi: String)
        +cetakSemua()
    }
```

## Diagram Alur

```mermaid
sequenceDiagram
    participant A as AuthService
    participant O as OrderService
    participant L as Logger.getInstance()
    A->>L: tambah("auth: user budi login")
    O->>L: tambah("order: pesanan INV-001 dibuat")
    O->>L: cetakSemua()
    L-->>O: Total baris log: 2
```

## Pemetaan Komponen

| Peran pattern | Class |
| --- | --- |
| Singleton | `after.Logger` |
| Client | `after.AuthService`, `after.OrderService` |
| Versi thread-safe | `threadsafety.SyncLogger` (Holder + synchronized) |
| Versi enum | `enumversion.EnumLogger` |

## Struktur Folder

```
src/
├── Main.java
├── before/        Logger, AuthService, OrderService, BeforeDemo
├── after/         Logger, AuthService, OrderService, AfterDemo
├── threadsafety/  SyncLogger, ConcurrencyDemo
└── enumversion/   EnumLogger, EnumDemo
```

## Urutan Pembuatan Class (Buat Ulang dari Nol)

### Persiapan

`File > New > Project...` -> Java -> Build system IntelliJ -> JDK 25 -> tentukan Location -> hapus centang *Add sample code* -> buat package `before`, `after`, `threadsafety`, `enumversion`.

### Langkah 2 – Logger (before) + dua client + BeforeDemo

**File:** `src/before/Logger.java`, `AuthService.java`, `OrderService.java`, `BeforeDemo.java`

**Kenapa sekarang:** memperlihatkan riwayat log yang terpecah.

**Tulis:**

```java
package before;

import java.util.ArrayList;
import java.util.List;

public class Logger {
    private List<String> baris = new ArrayList<>();

    public void tambah(String isi) {
        baris.add(isi);
        System.out.println("[LOG] " + isi);
    }

    public void cetakSemua() {
        System.out.println("Total baris log: " + baris.size());
    }
}
```

```java
public class AuthService {
    private final Logger logger = new Logger();

    public void login(String user) {
        logger.tambah("auth: user " + user + " login");
    }
}

public class OrderService {
    private final Logger logger = new Logger();

    public void buatPesanan(String id) {
        logger.tambah("order: pesanan " + id + " dibuat");
    }
}
```

Demo: `new AuthService().login("budi"); new OrderService().buatPesanan("INV-001"); new Logger().cetakSemua();`

**Cek:** Run -> dua baris `[LOG]` lalu `Total baris log: 0`.

**Checkpoint:** riwayat log terpecah.

### Langkah 3 – Logger menjadi Singleton (4 langkah)

**File:** `src/after/Logger.java`

**Kenapa sekarang:** client di langkah 4 membutuhkan `getInstance()`.

**Tulis:**

1. Constructor `private`
2. Field `private static Logger instance`
3. Method `public static Logger getInstance()`
4. `if (instance == null) instance = new Logger();`

```java
package after;

import java.util.ArrayList;
import java.util.List;

public class Logger {
    private List<String> baris = new ArrayList<>();

    // (1) constructor private
    private Logger() { }

    // (2) satu field static
    private static Logger instance;

    // (3) satu pintu akses
    public static Logger getInstance() {
        // (4) dibuat saat pertama dipakai
        if (instance == null) instance = new Logger();
        return instance;
    }

    public void tambah(String isi) {
        baris.add(isi);
        System.out.println("[LOG] " + isi);
    }

    public void cetakSemua() {
        System.out.println("Total baris log: " + baris.size());
    }
}
```

**Cek:** tulis `new Logger()` di class lain -> harus compile error, lalu hapus.

### Langkah 4 – Dua client (after) + AfterDemo

**File:** `src/after/AuthService.java`, `OrderService.java`, `AfterDemo.java`

**Kenapa sekarang:** client hanya boleh lewat `getInstance()`.

**Tulis:** ganti field kedua client menjadi `= Logger.getInstance();`; demo memanggil kedua modul, lalu `Logger.getInstance().cetakSemua();` dan mencetak `"Same object? " + (Logger.getInstance() == Logger.getInstance())`.

**Cek:** Run -> `Total baris log: 2`, `Same object? true`.

**Checkpoint:** semua modul menulis ke Logger yang sama.

### Langkah 5 – SyncLogger + ConcurrencyDemo

**File:** `src/threadsafety/SyncLogger.java`, `ConcurrencyDemo.java`

**Kenapa sekarang:** membuktikan Logger yang aman untuk thread.

**Tulis:** `SyncLogger` memakai Holder dan method `synchronized` (`tambah` tidak mencetak agar 100 baris tidak membanjiri output); `ConcurrencyDemo` menjalankan 5 thread x 20 `tambah` dengan `CountDownLatch`, `join` semua, mencetak `"5 komponen x 20 baris log = 100 baris"` lalu `SyncLogger.getInstance().cetakSemua()`.

**Cek:** Run -> `Total baris log: 100`.

### Langkah 6 – EnumLogger + EnumDemo

**File:** `src/enumversion/EnumLogger.java`, `EnumDemo.java`

**Kenapa sekarang:** varian Singleton dengan satu konstanta enum.

**Tulis:**

```java
package enumversion;

import java.util.ArrayList;
import java.util.List;

public enum EnumLogger {
    INSTANCE;

    private final List<String> baris = new ArrayList<>();

    public void tambah(String isi) {
        baris.add(isi);
        System.out.println("[LOG] " + isi);
    }

    public void cetakSemua() {
        System.out.println("Total baris log: " + baris.size());
    }
}
```

Demo: `EnumLogger.INSTANCE.tambah("enum: layanan mulai"); EnumLogger.INSTANCE.cetakSemua();`

**Cek:** Run -> `[LOG] enum: layanan mulai`, `Total baris log: 1`.

### Langkah 7 – Main

**File:** `src/Main.java`

**Kenapa sekarang:** merangkai semua demo.

**Tulis:** judul + demo berurutan: `=== Before ===`, `=== After (Singleton) ===`, `=== Thread Safety ===`, `=== Enum ===`, dengan baris kosong setelah tiap demo.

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
[LOG] auth: user budi login
[LOG] order: pesanan INV-001 dibuat
Total baris log: 0
```

`after.AfterDemo`

```
[LOG] auth: user budi login
[LOG] order: pesanan INV-001 dibuat
Total baris log: 2
Same object? true
```

`threadsafety.ConcurrencyDemo`

```
5 komponen x 20 baris log = 100 baris
Total baris log: 100
```

`enumversion.EnumDemo`

```
[LOG] enum: layanan mulai
Total baris log: 1
```

## Checklist Pattern

Singleton (slide 38):

- [x] Constructor private -> `private Logger()`
- [x] Tepat satu instance static -> `private static Logger instance`
- [x] `getInstance()` satu-satunya jalan masuk
- [x] Ada versi thread-safe -> `SyncLogger` (Holder + `synchronized`) dan `EnumLogger`
- [x] Tugas asli class tetap ada -> `tambah()` / `cetakSemua()`

## Kelebihan & Biaya

Satu riwayat log untuk seluruh aplikasi; objek dibuat saat pertama dipakai. Biaya (slide 15): semua modul bergantung pada state global yang tersembunyi sehingga sulit ditukar dengan logger palsu saat pengujian, dan pengujian bisa saling memengaruhi karena state bersama.

## Kapan Tidak Dipakai

Bila tiap modul memang butuh logger terpisah (mis. log per fitur), atau bila logger bisa dikirim lewat constructor (dependency injection) seperti pada package `injection/` di proyek `02-singleton-antrean-klinik`.

## Latihan

Belum ada latihan di proyek ini. Latihan Singleton tersedia di proyek `01-ccdp-week10-creational` dan `02-singleton-antrean-klinik`.
