# Kunci Jawaban – Perpustakaan (Singleton, Factory Method, Builder)

## Latihan 1 – Singleton: setting baru
**Ringkasan solusi:** Salin `LibraryConfig` versi after, tambah field `maxLoanDays = 14` beserta getter/setter. `AdminPage` mendapat method `ubahMaxLoanDays(int)` dan `LoanService` membaca nilai lewat `getInstance()`, sehingga keduanya pasti membaca objek yang sama.
**File dibuat / diubah:**

| File | Aksi |
| --- | --- |
| `kuncijawaban/latihan1/LibraryConfig.java` | salinan after + field `maxLoanDays` + getter/setter |
| `kuncijawaban/latihan1/AdminPage.java` | + method `ubahMaxLoanDays(int d)` |
| `kuncijawaban/latihan1/LoanService.java` | baru, membaca `config.getMaxLoanDays()` |
| `kuncijawaban/latihan1/Latihan1Demo.java` | baru |

**Kode inti:**
```java
private int maxLoanDays = 14;
public int getMaxLoanDays() { return maxLoanDays; }
public void setMaxLoanDays(int d) { maxLoanDays = d; }

// AdminPage
public void ubahMaxLoanDays(int d) {
    config.setMaxLoanDays(d);
    System.out.println("Admin saved max loan days: " + config.getMaxLoanDays());
}

// LoanService
public void cetakBatas() {
    System.out.println("LoanService max loan days: " + config.getMaxLoanDays());
}
```
**Output:**
```
Admin saved max loan days: 21
LoanService max loan days: 21
Same object? true
```
**Kaitan dengan materi:** Slide 4–10 (singleton menyimpan setting bersama; satu pintu akses `getInstance()`).
**Kesalahan umum:**
- Mencoba `new LibraryConfig()` di `LoanService` (tidak bisa compile karena constructor private).
- Membuat setter tanpa dipakai lewat `getInstance()`, sehingga nilainya tidak pernah terlihat oleh client lain.

## Latihan 2 – Singleton: double-checked locking
**Ringkasan solusi:** `instance` dideklarasikan `volatile`. `getInstance()` cek null di luar lock, lalu di dalam `synchronized` cek ulang sebelum membuat. Dua kali cek mencegah dua thread membuat dua objek; `volatile` mencegah thread lain melihat objek yang belum selesai dibuat.
**File dibuat / diubah:**

| File | Aksi |
| --- | --- |
| `kuncijawaban/latihan2/DclConfig.java` | baru |
| `kuncijawaban/latihan2/Latihan2Demo.java` | baru (pola `uji(...)` disalin dari `ThreadSafetyDemo`) |

**Kode inti:**
```java
private static volatile DclConfig instance;
public static final AtomicInteger CREATED = new AtomicInteger();

public static DclConfig getInstance() {
    if (instance == null) {
        synchronized (DclConfig.class) {
            if (instance == null) instance = new DclConfig();
        }
    }
    return instance;
}
```
**Output:**
```
DclConfig objects created: 1
```
**Kaitan dengan materi:** Slide 14 (perbandingan lazy / synchronized / holder); versi DCL adalah jalan tengah: hanya mengunci saat objek belum ada.
**Penjelasan wajib:**
- Cek pertama: jalan cepat setelah objek ada (tidak perlu lock).
- Cek kedua di dalam lock: dua thread bisa sama-sama lolos cek pertama; yang kedua masuk lock harus cek ulang agar tidak membuat objek kedua.
- `volatile`: menjamin tulisan ke `instance` terlihat penuh oleh thread lain (tidak melihat objek setengah jadi).
**Kesalahan umum:**
- Lupa `volatile`, sehingga jaminan visibilitas hilang walaupun pattern-nya terlihat benar.
- Hanya cek sekali, sehingga race tetap mungkin saat dua thread masuk bersamaan.

## Latihan 3 – Factory Method: kanal SMS
**Ringkasan solusi:** Tidak ada class lama yang diedit. `SmsSender implements Sender` dan `SmsReminder extends Reminder` dengan `create()` yang mengembalikan `new SmsSender()`. Demo menambahkan `new SmsReminder()` ke array yang sudah ada.
**File dibuat / diubah:**

| File | Aksi |
| --- | --- |
| `kuncijawaban/latihan3/SmsSender.java` | baru |
| `kuncijawaban/latihan3/SmsReminder.java` | baru |
| `kuncijawaban/latihan3/Latihan3Demo.java` | baru |

**Kode inti:**
```java
public class SmsSender implements Sender {
    public void kirim(Anggota anggota, String pesan) {
        System.out.println("[SMS to " + anggota.getTelepon() + "] " + pesan);
    }
}

public class SmsReminder extends Reminder {
    protected Sender create() { return new SmsSender(); }
}

Reminder[] reminders = { new EmailReminder(), new WhatsappReminder(),
                         new TelegramReminder(), new SmsReminder() };
```
**Output:**
```
[Email to budi@mail.com] Due tomorrow
[WhatsApp to 0812-1111] Due tomorrow
[Telegram to @budi] Due tomorrow
[SMS to 0812-1111] Due tomorrow
```
**Kaitan dengan materi:** Slide 21–23 (kanal baru = subclass baru; file lama diedit 0).
**Kesalahan umum:**
- Mengedit `LibraryServiceBefore` atau `SenderFactory` (seharusnya tidak perlu).
- Menulis interface `Sender` sendiri di package latihan sehingga implementasi tidak cocok dengan `Reminder`.

## Latihan 4 – Builder: batas perpanjangan
**Ringkasan solusi:** Salin `BookLoan` dan `BookLoanBuilder`, tambah field `maxRenewals` (default 0) di produk dan Builder, method `maxRenewals(int)`, validasi `0..3` di `build()` setelah cek `dueInDays`, dan tambahan `", renewals "` di `toString()`.
**File dibuat / diubah:**

| File | Aksi |
| --- | --- |
| `kuncijawaban/latihan4/BookLoan.java` | salinan + field `maxRenewals` |
| `kuncijawaban/latihan4/BookLoanBuilder.java` | salinan + field & method `maxRenewals` + validasi |
| `kuncijawaban/latihan4/Latihan4Demo.java` | baru |

**Kode inti:**
```java
public BookLoanBuilder maxRenewals(int n) { maxRenewals = n; return this; }

public BookLoan build() {
    if (dueInDays <= 0) throw new IllegalStateException("dueInDays must be more than 0");
    if (maxRenewals < 0 || maxRenewals > 3)
        throw new IllegalStateException("maxRenewals must be between 0 and 3");
    return new BookLoan(anggota, buku, dueInDays, kanal, note, reminder, sms, maxRenewals);
}

// toString() ditambah: ", renewals " + maxRenewals
```
**Output:**
```
Budi borrows "Clean Code" for 14 days, notify via whatsapp, reminder true, note: Return at desk 2, renewals 2
Rejected: maxRenewals must be between 0 and 3
```
**Kaitan dengan materi:** Slide 31–33 (satu tempat validasi di `build()`, produk tanpa setter).
**Kesalahan umum:**
- Memvalidasi di method `maxRenewals()` (sebaiknya di `build()`, satu tempat pemeriksaan).
- Menambah setter di produk, sehingga objek bisa diubah setelah jadi.

## Latihan 5 – Kenali strukturnya (tertulis)
**Ringkasan solusi:**
- **Potongan A = Simple Factory.** Satu method static + `switch` yang memilih product. Tipe baru berarti mengedit `switch`.
- **Potongan B = Factory Method.** Parent punya `abstract createButton()`, subclass yang memilih product; tipe baru = subclass baru, tanpa mengedit yang lama.
- **Potongan C = bukan Factory Method dan bukan Simple Factory.** Hanya membungkus `new`, tidak ada pilihan dan tidak ada subclass. Nama "Factory" tidak membuatnya menjadi pattern.
**Kaitan dengan materi:** Slide 39 (nama pattern ditentukan oleh struktur, bukan label).
**Kesalahan umum:**
- Menjawab B sebagai Simple Factory karena ada kata `createButton` (penentu sebenarnya: abstract method di parent + subclass).
- Mengira C adalah Factory karena nama class-nya `PdfFactory`.
