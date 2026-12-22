# Singleton, Factory Method, Builder – Perpustakaan

Singleton membuat sebuah class punya tepat satu objek; Factory Method menyerahkan pilihan class yang dibuat kepada subclass; Builder membangun objek rumit selangkah demi selangkah. Proyek ini berisi ketiganya dalam kasus perpustakaan sesuai slide Minggu 10.

## Posisi di Alur Belajar
Tahap 0–10 pada Alur Belajar Minggu 10 (lihat [../README.md](../README.md)). Proyek ini adalah contoh dari slide dan dipakai sebagai rujukan saat mengerjakan proyek lain.

## Masalah (Before)
Tanpa Singleton, setiap class membuat konfigurasi sendiri sehingga salinan bisa saling berbeda:

```java
// LibraryConfig: constructor public
public class LibraryConfig {
    private double fineRate = 0.01;
    public LibraryConfig() { }
    public double getFineRate() { return fineRate; }
    public void setFineRate(double r) { fineRate = r; }
}

// setiap class membuat salinan sendiri
public class LateFeeCalculator {
    private final LibraryConfig config = new LibraryConfig();
}

public class ReportService {
    private final LibraryConfig config = new LibraryConfig();
}
```

Output `singleton.before.BeforeSingletonDemo` (setelah Admin mengubah denda menjadi 2%):

```
Admin saved fine rate: 0.02
Fee for Rp10000, 2 days late: 200.0
Report shows fine rate: 0.01
```

Denda dan laporan tetap memakai 1% karena masing-masing punya salinan sendiri.

## Solusi (After)
```java
public class LibraryConfig {
    private double fineRate = 0.01;

    // (1) constructor private
    private LibraryConfig() { }

    // (2) satu field static
    private static LibraryConfig instance;

    // (3) satu pintu akses
    public static LibraryConfig getInstance() {
        // (4) dibuat saat pertama dipakai
        if (instance == null) instance = new LibraryConfig();
        return instance;
    }

    public double getFineRate() { return fineRate; }
    public void setFineRate(double r) { fineRate = r; }
}

// client memakai objek yang sama
public class LateFeeCalculator {
    private final LibraryConfig config = LibraryConfig.getInstance();
}
```

Output `singleton.after.AfterSingletonDemo`:

```
Admin saved fine rate: 0.02
Fee for Rp10000, 2 days late: 400.0
Report shows fine rate: 0.02
Same object? true
```

## Diagram Class

### Singleton (package `singleton.after`)

```mermaid
classDiagram
    class LibraryConfig {
        -instance$ LibraryConfig
        -fineRate : double
        -LibraryConfig()
        +getInstance()$ LibraryConfig
        +getFineRate() double
        +setFineRate(r: double)
    }
    class AdminPage {
        -config : LibraryConfig
        +ubahFineRate(r: double)
    }
    class LateFeeCalculator {
        -config : LibraryConfig
        +hitung(buku: Buku, hariTerlambat: int) double
    }
    class ReportService {
        -config : LibraryConfig
        +cetak()
    }
    class Buku {
        -judul : String
        -harga : int
        +getJudul() String
        +getHarga() int
    }
    AdminPage ..> LibraryConfig
    LateFeeCalculator ..> LibraryConfig
    ReportService ..> LibraryConfig
    LateFeeCalculator ..> Buku
```

Versi `before` (package `singleton.before`) berisi class yang sama tetapi tanpa langkah Singleton: constructor `LibraryConfig` public dan setiap client membuat `new LibraryConfig()` sendiri.

### Singleton – varian (Cookies & thread safety)

```mermaid
classDiagram
    class Cookies {
        -cookies$ Cookies
        -Cookies()
        +getCookies()$ Cookies
        +lakukanSesuatu()
    }
    class InstanceCounter {
        +LAZY$ AtomicInteger
        +SYNC$ AtomicInteger
        +HOLDER$ AtomicInteger
        +ENUM$ AtomicInteger
    }
    class LazyConfig {
        -LazyConfig()
        +getInstance()$ LazyConfig
        +getFineRate() double
    }
    class SynchronizedConfig {
        -SynchronizedConfig()
        +getInstance()$ SynchronizedConfig
        +getFineRate() double
    }
    class HolderConfig {
        -HolderConfig()
        +getInstance()$ HolderConfig
        +getFineRate() double
    }
    class EnumConfig {
        <<enum>>
        INSTANCE
        +getFineRate() double
    }
    LazyConfig ..> InstanceCounter
    SynchronizedConfig ..> InstanceCounter
    HolderConfig ..> InstanceCounter
    EnumConfig ..> InstanceCounter
```

### Factory Method (product, creator, Simple Factory, before)

```mermaid
classDiagram
    class Anggota {
        -nama : String
        -email : String
        -telepon : String
        -chatId : String
        +getNama() String
        +getEmail() String
        +getTelepon() String
        +getChatId() String
    }
    class Buku {
        -judul : String
        -harga : int
        +getJudul() String
        +getHarga() int
    }
    class Sender {
        <<interface>>
        +kirim(anggota: Anggota, pesan: String)
    }
    class EmailSender {
        +kirim(anggota: Anggota, pesan: String)
    }
    class WhatsappSender {
        +kirim(anggota: Anggota, pesan: String)
    }
    class TelegramSender {
        +kirim(anggota: Anggota, pesan: String)
    }
    class Reminder {
        <<abstract>>
        #create() Sender
        +remind(a: Anggota)
        +remind(a: Anggota, pesan: String)
    }
    class EmailReminder {
        #create() Sender
    }
    class WhatsappReminder {
        #create() Sender
    }
    class TelegramReminder {
        #create() Sender
    }
    class SenderFactory {
        +create(kanal: String)$ Sender
    }
    class ReminderService {
        +remind(a: Anggota, kanal: String)
    }
    class LibraryServiceBefore {
        +kirimPengingat(a: Anggota, kanal: String, msg: String)
        +pinjam(a: Anggota, b: Buku, kanal: String)
        +kembalikan(a: Anggota, b: Buku, kanal: String)
    }
    EmailSender ..|> Sender
    WhatsappSender ..|> Sender
    TelegramSender ..|> Sender
    EmailReminder --|> Reminder
    WhatsappReminder --|> Reminder
    TelegramReminder --|> Reminder
    Reminder ..> Sender : creates
    SenderFactory ..> Sender : creates
    ReminderService ..> SenderFactory
    LibraryServiceBefore ..> Sender : creates
    Sender ..> Anggota
    LibraryServiceBefore ..> Buku
```

### Builder (product + builder + model)

```mermaid
classDiagram
    class Anggota {
        -nama : String
        -email : String
        -telepon : String
        -chatId : String
        +getNama() String
        +getEmail() String
        +getTelepon() String
        +getChatId() String
    }
    class Buku {
        -judul : String
        -harga : int
        +getJudul() String
        +getHarga() int
    }
    class BookLoan {
        -anggota : Anggota
        -buku : Buku
        -dueInDays : int
        -kanal : String
        -note : String
        -reminder : boolean
        -sms : boolean
        -BookLoan(anggota, buku, dueInDays, kanal, note, reminder, sms)
        +getAnggota() Anggota
        +getBuku() Buku
        +getDueInDays() int
        +getKanal() String
        +getNote() String
        +isReminder() boolean
        +isSms() boolean
    }
    class BookLoanBuilder {
        -anggota : Anggota
        -buku : Buku
        -dueInDays : int
        -kanal : String
        -note : String
        -reminder : boolean
        -sms : boolean
        +BookLoanBuilder(anggota: Anggota, buku: Buku)
        +dueInDays(n) BookLoanBuilder
        +notifyVia(k) BookLoanBuilder
        +note(n) BookLoanBuilder
        +withReminder() BookLoanBuilder
        +viaSms() BookLoanBuilder
        +build() BookLoan
    }
    BookLoanBuilder ..> BookLoan : uses
    BookLoan --> Anggota
    BookLoan --> Buku
```

Package `builder.before` berisi `BookLoan` versi constructor publik 7 argumen (lihat `## Masalah`).

## Diagram Alur
```mermaid
sequenceDiagram
    participant Admin as AdminPage
    participant C as LibraryConfig.getInstance()
    participant Fee as LateFeeCalculator
    participant Rep as ReportService
    Admin->>C: getInstance()
    C-->>Admin: objek satu-satunya
    Admin->>C: setFineRate(0.02)
    Fee->>C: getInstance()
    C-->>Fee: objek yang sama (fineRate 0.02)
    Rep->>C: getInstance()
    C-->>Rep: objek yang sama (fineRate 0.02)
```

## Pemetaan Komponen
| Peran pattern | Class |
| --- | --- |
| Singleton | `singleton.after.LibraryConfig` |
| Client | `AdminPage`, `LateFeeCalculator`, `ReportService` |
| Product (interface) | `factorymethod.Sender` |
| Concrete product | `EmailSender`, `WhatsappSender`, `TelegramSender` |
| Creator (abstract) | `factorymethod.Reminder` |
| Concrete creator | `EmailReminder`, `WhatsappReminder`, `TelegramReminder` |
| Produk Builder | `builder.BookLoan` |
| Builder | `BookLoanBuilder` |

## Struktur Folder
```
src/
├── Main.java
├── model/            Anggota, Buku
├── singleton/
│   ├── before/       LibraryConfig, AdminPage, LateFeeCalculator, ReportService, BeforeSingletonDemo
│   ├── after/        LibraryConfig, AdminPage, LateFeeCalculator, ReportService, AfterSingletonDemo
│   ├── cookies/      Cookies, CookiesDemo
│   └── threadsafety/ InstanceCounter, LazyConfig, SynchronizedConfig, HolderConfig, EnumConfig, ThreadSafetyDemo
├── factorymethod/    Sender, EmailSender, WhatsappSender, TelegramSender,
│                     Reminder, EmailReminder, WhatsappReminder, TelegramReminder, FactoryMethodDemo
│   ├── before/       LibraryServiceBefore, BeforeFactoryDemo
│   └── simplefactory/ SenderFactory, ReminderService, SimpleFactoryDemo
├── builder/          BookLoan, BookLoanBuilder, BuilderDemo
│   └── before/       BookLoan, BeforeBuilderDemo
└── kuncijawaban/     latihan1..latihan4
```

## Slide -> File
| Slide | Isi | File |
| --- | --- | --- |
| 7–8 | Masalah & solusi Singleton | `singleton/before/*`, `singleton/after/*` |
| 11–12 | Contoh Cookies | `singleton/cookies/*` |
| 14 | Thread safety (lazy, synchronized, holder, enum) | `singleton/threadsafety/*` |
| 19 | If/else tersebar | `factorymethod/before/*` |
| 20 | Simple Factory | `factorymethod/simplefactory/*` |
| 22–25 | Factory Method | `factorymethod/Reminder`, `factorymethod/*Reminder`, `FactoryMethodDemo` |
| 30 | Constructor banyak argumen | `builder/before/*` |
| 31–33 | Builder | `builder/*` |

Perbandingan 4 varian thread safety (slide 14) ada di `singleton/threadsafety/ThreadSafetyDemo`:
`LazyConfig` (tidak aman, kadang > 1 objek), `SynchronizedConfig` (aman, setiap panggilan mengambil lock), `HolderConfig` (aman, JVM memuat Holder sekali), `EnumConfig` (aman, satu konstanta enum).

## Urutan Pembuatan Class (Buat Ulang dari Nol)
### Persiapan
`File > New > Project...` -> Java -> Build system IntelliJ -> JDK 25 -> tentukan Location -> hapus centang *Add sample code* -> buat package `model`, `singleton.before`, dst.

### Langkah A2 – Buku
**File:** `src/model/Buku.java`
**Kenapa sekarang:** semua demo butuh data buku.
**Tulis:**
```java
package model;

public class Buku {
    private String judul;
    private int harga;

    public Buku(String judul, int harga) {
        this.judul = judul;
        this.harga = harga;
    }

    public String getJudul() {
        return judul;
    }

    public int getHarga() {
        return harga;
    }
}
```
**Cek:** kompilasi tanpa error.

### Langkah A3 – Anggota
**File:** `src/model/Anggota.java`
**Kenapa sekarang:** peminjam (Budi) dipakai di semua demo.
**Tulis:**
```java
package model;

public class Anggota {
    private String nama;
    private String email;
    private String telepon;
    private String chatId;

    public Anggota(String nama, String email, String telepon) {
        this.nama = nama;
        this.email = email;
        this.telepon = telepon;
        this.chatId = "@" + nama.toLowerCase();
    }

    public Anggota(String nama, String email, String telepon, String chatId) {
        this.nama = nama;
        this.email = email;
        this.telepon = telepon;
        this.chatId = chatId;
    }

    public String getNama() { return nama; }
    public String getEmail() { return email; }
    public String getTelepon() { return telepon; }
    public String getChatId() { return chatId; }
}
```
**Cek:** `new Anggota("Budi", "budi@mail.com", "0812-1111").getChatId()` mencetak `@budi`.

**Checkpoint grup A:** kedua class model ada dan bisa dipakai.

### Langkah B1 – LibraryConfig (before)
**File:** `src/singleton/before/LibraryConfig.java`
**Kenapa sekarang:** versi before menunjukkan masalah salinan ganda.
**Tulis:**
```java
package singleton.before;

public class LibraryConfig {
    private double fineRate = 0.01;

    public LibraryConfig() { }

    public double getFineRate() {
        return fineRate;
    }

    public void setFineRate(double r) {
        fineRate = r;
    }
}
```
**Cek:** constructor public, bisa `new LibraryConfig()`.

### Langkah B2 – Tiga client (before)
**File:** `src/singleton/before/LateFeeCalculator.java`, `ReportService.java`, `AdminPage.java`
**Kenapa sekarang:** masing-masing membuat salinan `new LibraryConfig()` sendiri.
**Tulis:** setiap class memakai field `private final LibraryConfig config = new LibraryConfig();`

`LateFeeCalculator`:
```java
package singleton.before;

import model.Buku;

public class LateFeeCalculator {
    private final LibraryConfig config = new LibraryConfig();

    public double hitung(Buku buku, int hariTerlambat) {
        return buku.getHarga() * config.getFineRate() * hariTerlambat;
    }
}
```
`AdminPage`:
```java
package singleton.before;

public class AdminPage {
    private final LibraryConfig config = new LibraryConfig();

    public void ubahFineRate(double r) {
        config.setFineRate(r);
        System.out.println("Admin saved fine rate: " + config.getFineRate());
    }
}
```
`ReportService`:
```java
package singleton.before;

public class ReportService {
    private final LibraryConfig config = new LibraryConfig();

    public void cetak() {
        System.out.println("Report shows fine rate: " + config.getFineRate());
    }
}
```
**Cek:** kompilasi tanpa error.

### Langkah B3 – BeforeSingletonDemo
**File:** `src/singleton/before/BeforeSingletonDemo.java`
**Kenapa sekarang:** memperlihatkan bug: fee 200.0 tapi report 0.01.
**Tulis:**
```java
package singleton.before;

import model.Buku;

public class BeforeSingletonDemo {
    public static void main(String[] args) {
        Buku buku = new Buku("Clean Code", 10000);
        new AdminPage().ubahFineRate(0.02);
        double fee = new LateFeeCalculator().hitung(buku, 2);
        System.out.println("Fee for Rp" + buku.getHarga() + ", 2 days late: " + fee);
        new ReportService().cetak();
    }
}
```
**Cek:** Run -> fee `200.0`, report `0.01`.

### Langkah B4 – Ubah LibraryConfig menjadi Singleton
**File:** `src/singleton/after/LibraryConfig.java`
**Kenapa sekarang:** client di langkah B5 membutuhkan `getInstance()`.
**Tulis:**
1. Constructor `private`
2. Field `private static LibraryConfig instance`
3. Method `public static LibraryConfig getInstance()`
4. `if (instance == null) instance = new LibraryConfig();`

```java
package singleton.after;

public class LibraryConfig {
    private double fineRate = 0.01;

    // (1) constructor private
    private LibraryConfig() { }

    // (2) satu field static
    private static LibraryConfig instance;

    // (3) satu pintu akses
    public static LibraryConfig getInstance() {
        // (4) dibuat saat pertama dipakai
        if (instance == null) instance = new LibraryConfig();
        return instance;
    }

    public double getFineRate() {
        return fineRate;
    }

    public void setFineRate(double r) {
        fineRate = r;
    }
}
```
**Cek:** coba tulis `new LibraryConfig()` di class lain -> harus compile error, lalu hapus.

### Langkah B5 – Tiga client (after) + AfterSingletonDemo
**File:** `src/singleton/after/*` (client + demo)
**Kenapa sekarang:** client hanya boleh lewat satu pintu.
**Tulis:** ganti field pada ketiga client menjadi `LibraryConfig.getInstance();` dan demo menambah baris pembanding objek.
```java
// LateFeeCalculator, AdminPage, ReportService (after):
private final LibraryConfig config = LibraryConfig.getInstance();
```
```java
package singleton.after;

import model.Buku;

public class AfterSingletonDemo {
    public static void main(String[] args) {
        Buku buku = new Buku("Clean Code", 10000);
        new AdminPage().ubahFineRate(0.02);
        double fee = new LateFeeCalculator().hitung(buku, 2);
        System.out.println("Fee for Rp" + buku.getHarga() + ", 2 days late: " + fee);
        new ReportService().cetak();
        System.out.println("Same object? " + (LibraryConfig.getInstance() == LibraryConfig.getInstance()));
    }
}
```
**Cek:** Run -> fee `400.0`, report `0.02`, `Same object? true`.

### Langkah B6 – Cookies
**File:** `src/singleton/cookies/Cookies.java`, `CookiesDemo.java`
**Kenapa sekarang:** contoh kedua Singleton dari dosen (slide 11–12).
**Tulis:**
```java
package singleton.cookies;

public class Cookies {
    private static Cookies cookies;

    private Cookies() {
        System.out.println("Cookies object created");
    }

    public static synchronized Cookies getCookies() {
        if (cookies == null) cookies = new Cookies();
        return cookies;
    }

    public void lakukanSesuatu() {
        System.out.println("Cookies is doing something");
    }
}
```
**Cek:** dua kali `getCookies()` mengembalikan objek yang sama; constructor hanya berjalan sekali.

**Checkpoint grup B:** output `BeforeSingletonDemo` = slide 7, output `AfterSingletonDemo` = slide 8, `Same object? true`.

### Langkah B7 – Empat varian thread safety
**File:** `src/singleton/threadsafety/*`
**Kenapa sekarang:** slide 14 membandingkan lazy, synchronized, holder, dan enum.
**Tulis:** `InstanceCounter` (empat `AtomicInteger`), lalu `LazyConfig`, `SynchronizedConfig`, `HolderConfig`, `EnumConfig` (masing-masing menaikkan counter-nya; `LazyConfig` dan `SynchronizedConfig` memakai `Thread.sleep(10)` di constructor).
**Cek:** kompilasi tanpa error.

### Langkah B8 – ThreadSafetyDemo
**File:** `src/singleton/threadsafety/ThreadSafetyDemo.java`
**Kenapa sekarang:** menjalankan 100 thread per varian dan menghitung objek yang dibuat.
**Tulis:** method `uji(...)` dengan `CountDownLatch` (lihat source), lalu panggil untuk LazyConfig, SynchronizedConfig, HolderConfig, EnumConfig (untuk enum: `() -> EnumConfig.INSTANCE.getFineRate()`).
**Cek:** Run beberapa kali -> LazyConfig bisa > 1 (setiap run boleh beda), lainnya selalu 1.

### Langkah C1 – Sender
**File:** `src/factorymethod/Sender.java`
**Kenapa sekarang:** product dibuat pertama karena semua bergantung padanya.
**Tulis:**
```java
package factorymethod;

import model.Anggota;

public interface Sender {
    void kirim(Anggota anggota, String pesan);
}
```
**Cek:** kompilasi tanpa error.

### Langkah C2 – EmailSender & WhatsappSender
**File:** `src/factorymethod/EmailSender.java`, `WhatsappSender.java`
**Kenapa sekarang:** dua kanal pertama dari slide.
**Tulis:** masing-masing `implements Sender` dan mencetak `[Email to <email>] <pesan>` atau `[WhatsApp to <telepon>] <pesan>`.

### Langkah C3 – LibraryServiceBefore (2 kanal) -> BeforeFactoryDemo
**File:** `src/factorymethod/before/*`
**Kenapa sekarang:** versi awal if/else (email & whatsapp) untuk dipakai di simulasi berikutnya.
**Tulis:** `LibraryServiceBefore` dengan 3 method berisi if/else yang sama (new EmailSender / new WhatsappSender), `BeforeFactoryDemo` memanggil 2 baris pertama. Versi sementara (email & whatsapp) diganti versi lengkap di langkah C4.
```java
public void kirimPengingat(Anggota a, String kanal, String msg) {
    if (kanal.equals("email"))
        new EmailSender().kirim(a, msg);
    else if (kanal.equals("whatsapp"))
        new WhatsappSender().kirim(a, msg);
}
// blok yang sama disalin di pinjam() dan kembalikan()
```
**Cek:** 2 kanal jalan.

### Langkah C4 – [Kebutuhan baru] Telegram
**File:** `src/factorymethod/TelegramSender.java` + tambah cabang telegram di 3 method + baris ke-3 demo
**Kenapa sekarang:** mensimulasikan kanal baru = 1 file baru + 3 method diedit.
**Tulis:** `TelegramSender` mencetak `[Telegram to <chatId>] <pesan>`; tambah `else if (kanal.equals("telegram")) new TelegramSender().kirim(a, msg);` di ketiga method; demo memanggil `s.kembalikan(budi, cleanCode, "telegram")`.
**Cek:** output final 3 baris. *Berapa file lama yang kamu edit?* Jawaban: 1 file (`LibraryServiceBefore`), 3 method.

### Langkah C5 – SenderFactory -> ReminderService -> SimpleFactoryDemo
**File:** `src/factorymethod/simplefactory/*`
**Kenapa sekarang:** slide 20 memindahkan semua `new` ke satu method.
**Tulis:**
```java
package factorymethod.simplefactory;

import factorymethod.EmailSender;
import factorymethod.Sender;
import factorymethod.TelegramSender;
import factorymethod.WhatsappSender;

public class SenderFactory {
    public static Sender create(String kanal) {
        switch (kanal) {
            case "email": return new EmailSender();
            case "whatsapp": return new WhatsappSender();
            case "telegram": return new TelegramSender();
            default: throw new IllegalArgumentException("unknown channel: " + kanal);
        }
    }
}
```
`ReminderService.remind(a, kanal)` memanggil `SenderFactory.create(kanal).kirim(a, "Due tomorrow")`; demo memanggil 3 kanal lalu typo `"emial"` dalam try/catch yang mencetak `Error: ...`.
**Cek:** 3 kanal + error typo; kanal salah berhenti dengan exception, bukan diam.

### Langkah C6 – Reminder (abstract creator)
**File:** `src/factorymethod/Reminder.java`
**Kenapa sekarang:** slide 22–25: parent memegang `create()`, subclass yang memilih.
**Tulis:**
```java
package factorymethod;

import model.Anggota;

public abstract class Reminder {
    protected abstract Sender create();

    public void remind(Anggota a) {
        remind(a, "Due tomorrow");
    }

    public void remind(Anggota a, String pesan) {
        create().kirim(a, pesan);
    }
}
```
**Cek:** class abstract tidak bisa di-instantiate.

### Langkah C7 – Dua concrete creator -> FactoryMethodDemo (tanpa telegram)
**File:** `src/factorymethod/EmailReminder.java`, `WhatsappReminder.java`, `FactoryMethodDemo.java`
**Kenapa sekarang:** dua subclass pertama; telegram menyusul di C8.
**Tulis:** masing-masing `extends Reminder` dengan `create()` mengembalikan sender pasangannya; demo dengan array berisi EmailReminder dan WhatsappReminder plus baris overload `new EmailReminder().remind(budi, "Buku Anda sudah jatuh tempo")`.
**Cek:** 2 baris + baris overload.

### Langkah C8 – [Kebutuhan baru] TelegramReminder
**File:** `src/factorymethod/TelegramReminder.java` + tambah ke array
**Kenapa sekarang:** kanal baru = 1 class baru, 0 class lama diedit.
**Tulis:** `TelegramReminder extends Reminder` dengan `create()` mengembalikan `new TelegramSender()`; tambah `new TelegramReminder()` ke array demo.
**Cek:** output final 4 baris. *Berapa file lama yang kamu edit?* Jawaban: 0.

**Checkpoint grup C:** output `BeforeFactoryDemo` slide 19, `SimpleFactoryDemo` slide 20, `FactoryMethodDemo` slide 25.

### Langkah D1 – builder/before/BookLoan -> BeforeBuilderDemo
**File:** `src/builder/before/*`
**Kenapa sekarang:** slide 30: constructor 7 argumen bisa tertukar tapi tetap compile.
**Tulis:**
```java
package builder.before;

import model.Anggota;
import model.Buku;

public class BookLoan {
    private Anggota anggota;
    private Buku buku;
    private int days;
    private String kanal;
    private String note;
    private boolean reminder;
    private boolean sms;

    public BookLoan(Anggota anggota, Buku buku, int days, String kanal, String note, boolean reminder, boolean sms) {
        this.anggota = anggota;
        this.buku = buku;
        this.days = days;
        this.kanal = kanal;
        this.note = note;
        this.reminder = reminder;
        this.sms = sms;
    }

    public String toString() {
        return anggota.getNama() + " borrows \"" + buku.getJudul() + "\" for " + days
                + " days, notify via " + kanal + ", reminder " + reminder + ", sms " + sms;
    }
}
```
Demo mencetak judul, lalu `new BookLoan(budi, cleanCode, 14, "email", null, false, true)` (sengaja tertukar), lalu baris "Oops".
**Cek:** output memperlihatkan `reminder false, sms true` padahal yang diinginkan kebalikannya.

### Langkah D2 – builder/BookLoan: produk
**File:** `src/builder/BookLoan.java`
**Kenapa sekarang:** produk Builder di langkah D3 membutuhkan field final + constructor yang tidak bisa dipakai dari luar package.
**Tulis:** field `private final` (`anggota`, `buku`, `dueInDays`, `kanal`, `note`, `reminder`, `sms`), constructor package-private `BookLoan(Anggota, Buku, int, String, String, boolean, boolean)`, getter semua field, dan `toString()` dengan format slide 33.
**Cek:** `new BookLoan(...)` di luar package `builder` -> compile error.

### Langkah D3 – BookLoanBuilder
**File:** `src/builder/BookLoanBuilder.java` (class terpisah, relasi uses ke `BookLoan`)
**Kenapa sekarang:** nilai wajib -> nilai opsional -> method return this -> build().
**Tulis:**
```java
public class BookLoanBuilder {
    // (1) nilai wajib di constructor Builder
    private final Anggota anggota;
    private final Buku buku;
    private int dueInDays = 7;
    private String kanal = "email";
    private String note = "";
    private boolean reminder = false;
    private boolean sms = false;

    public BookLoanBuilder(Anggota anggota, Buku buku) {
        this.anggota = anggota;
        this.buku = buku;
    }

    // (2) langkah opsional mengembalikan this
    public BookLoanBuilder dueInDays(int n) { dueInDays = n; return this; }
    public BookLoanBuilder notifyVia(String k) { kanal = k; return this; }
    public BookLoanBuilder note(String n) { note = n; return this; }
    public BookLoanBuilder withReminder() { reminder = true; return this; }
    public BookLoanBuilder viaSms() { sms = true; return this; }

    // (3) build() memeriksa dulu
    public BookLoan build() {
        if (dueInDays <= 0) throw new IllegalStateException("dueInDays must be more than 0");
        return new BookLoan(anggota, buku, dueInDays, kanal, note, reminder, sms);
    }
}
```
**Cek:** `dueInDays <= 0` ditolak oleh `build()`.

### Langkah D4 – BuilderDemo
**File:** `src/builder/BuilderDemo.java`
**Kenapa sekarang:** output slide 33.
**Tulis:** pinjaman valid `.dueInDays(14).notifyVia("whatsapp").note("Return at desk 2").withReminder().build()`, lalu try `new BookLoanBuilder(budi, cleanCode).dueInDays(0).build()` dengan catch `IllegalStateException` -> `"Rejected: " + e.getMessage()`.
**Cek:** output sama dengan slide 33.

**Checkpoint grup D:** `BeforeBuilderDemo` memperlihatkan argumen tertukar; `BuilderDemo` memperlihatkan langkah bernama + validasi.

### Langkah E1 – Main
**File:** `src/Main.java`
**Kenapa sekarang:** merangkai semua demo.
**Tulis:** untuk tiap demo: cetak judul (`=== Singleton: before ===` dst.), panggil `Xxx.main(new String[0])`, cetak baris kosong.
**Cek:** Run `Main` -> semua demo tampil berurutan.

## Cara Menjalankan
**IntelliJ:** buka folder proyek ini, klik kanan class demo (mis. `builder.BuilderDemo`) > Run.

**Terminal:**
```bash
export JAVA_HOME="/Applications/IntelliJ IDEA.app/Contents/jbr/Contents/Home"
export PATH="$JAVA_HOME/bin:$PATH"
javac -d out $(find src -name "*.java")
java -cp out singleton.after.AfterSingletonDemo
java -cp out Main
```

## Contoh Output
`singleton.before.BeforeSingletonDemo`
```
Admin saved fine rate: 0.02
Fee for Rp10000, 2 days late: 200.0
Report shows fine rate: 0.01
```
`singleton.after.AfterSingletonDemo`
```
Admin saved fine rate: 0.02
Fee for Rp10000, 2 days late: 400.0
Report shows fine rate: 0.02
Same object? true
```
`singleton.cookies.CookiesDemo`
```
Cookies object created
Cookies is doing something
Cookies is doing something
Same object? true
```
`singleton.threadsafety.ThreadSafetyDemo`
```
LazyConfig objects created: 2 (may differ each run)
SynchronizedConfig objects created: 1
HolderConfig objects created: 1
EnumConfig objects created: 1
```
(jumlah objek LazyConfig bisa berbeda tiap kali dijalankan)

`factorymethod.before.BeforeFactoryDemo`
```
[Email to budi@mail.com] Due tomorrow
[WhatsApp to 0812-1111] Borrowed: Clean Code
[Telegram to @budi] Returned: Clean Code
```
`factorymethod.simplefactory.SimpleFactoryDemo`
```
[Email to budi@mail.com] Due tomorrow
[WhatsApp to 0812-1111] Due tomorrow
[Telegram to @budi] Due tomorrow
Error: unknown channel: emial
```
`factorymethod.FactoryMethodDemo`
```
[Email to budi@mail.com] Due tomorrow
[WhatsApp to 0812-1111] Due tomorrow
[Telegram to @budi] Due tomorrow
[Email to budi@mail.com] Buku Anda sudah jatuh tempo
```
`builder.before.BeforeBuilderDemo`
```
Intended: reminder true, sms false
Budi borrows "Clean Code" for 14 days, notify via email, reminder false, sms true
Oops: reminder and sms were swapped, but it still compiles.
```
`builder.BuilderDemo`
```
Budi borrows "Clean Code" for 14 days, notify via whatsapp, reminder true, note: Return at desk 2
Rejected: dueInDays must be more than 0
```

## Checklist Pattern
**Singleton (slide 38):**
- [x] Constructor private -> `LibraryConfig()` private
- [x] Tepat satu instance static -> `private static LibraryConfig instance`
- [x] `getInstance()` satu-satunya jalan masuk
- [x] Ada versi thread-safe -> `SynchronizedConfig`, `HolderConfig`, `EnumConfig`
- [x] Tugas asli class tetap ada -> getter/setter `fineRate`

**Factory Method (slide 39):**
- [x] Parent punya `abstract create()` -> `Reminder.create()`
- [x] Setiap subclass mengembalikan product-nya -> `EmailReminder` -> `EmailSender`, dst.
- [x] Caller tidak menulis `new EmailSender()` -> ditulis di `create()` subclass
- [x] Kanal baru = subclass baru -> `TelegramReminder` tanpa mengedit class lama

**Builder (slide 40):**
- [x] Nilai wajib di constructor Builder -> `BookLoanBuilder(Anggota, Buku)`
- [x] Nilai opsional berupa method `return this` -> `dueInDays(...)`, `notifyVia(...)`, dst.
- [x] `build()` memeriksa nilai -> cek `dueInDays > 0`
- [x] Constructor produk tidak public -> `BookLoan(...)` package-private, hanya `BookLoanBuilder` yang memakai
- [x] Produk tanpa setter setelah jadi

## Kelebihan & Biaya
**Singleton:** satu objek untuk pengaturan bersama, dibuat saat pertama dipakai. Biaya: dependensi tersembunyi, state global menyulitkan pengujian, perlu perhatian pada thread (slide 15).
**Factory Method:** pemanggil tidak perlu tahu class asli; kanal baru = subclass baru. Biaya: satu pasang creator-product ekstra per varian, lebih banyak class untuk dibaca dan diuji (slide 26).
**Builder:** langkah bernama, nilai opsional bisa dilewati, validasi terpusat, produk immutable. Biaya: satu class Builder ekstra dan lebih banyak kode dibanding constructor biasa (slide 34).

## Kapan Tidak Dipakai
- Singleton: kalau tidak harus tepat satu objek; lebih baik buat satu objek di `main()` dan kirim lewat constructor (injection, slide 15).
- Factory Method: kalau hanya ada satu jenis product (berlebihan, slide 26); untuk pilihan by-string cukup Simple Factory.
- Builder: kalau objek hanya punya 2–3 parameter (slide 40) — constructor biasa cukup.

## Latihan
| No | Latihan | Tingkat | Tautan |
| --- | --- | --- | --- |
| 1 | Singleton: setting baru | ⭐ | [LATIHAN.md](LATIHAN.md) / [KUNCI_JAWABAN.md](KUNCI_JAWABAN.md) |
| 2 | Singleton: double-checked locking | ⭐⭐ | idem |
| 3 | Factory Method: kanal SMS | ⭐ | idem |
| 4 | Builder: batas perpanjangan | ⭐⭐ | idem |
| 5 | Kenali strukturnya (tertulis) | ⭐⭐ | idem |
