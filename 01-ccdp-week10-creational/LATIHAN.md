# Latihan – Perpustakaan (Singleton, Factory Method, Builder)

> Kerjakan dulu sebelum membuka KUNCI_JAWABAN.md.
> Tempat mengerjakan: buat package `latihan.latihanN` di `src/`.

## Latihan 1 – Singleton: setting baru (⭐)
**Pattern:** Singleton
**Tujuan:** Menambah pengaturan baru pada singleton yang sudah ada, tanpa membuat salinan objek.
**Soal:** `LibraryConfig` saat ini hanya menyimpan `fineRate`. Tambahkan setting baru `maxLoanDays` (default 14). Buat `LoanService` yang membaca nilainya, dan ubah `AdminPage` agar bisa mengubahnya menjadi 21. Buktikan kedua class melihat objek yang sama.
**Batasan:** Constructor `LibraryConfig` tetap private; client hanya boleh lewat `getInstance()`.
**Petunjuk:**
1. Salin `singleton.after.LibraryConfig` ke package `latihan.latihan1`, lalu tambah field, getter, dan setter untuk `maxLoanDays`.
2. Buat `AdminPage`, `LoanService`, dan `Latihan1Demo` dengan pola field `= LibraryConfig.getInstance()`.
**Output yang diharapkan:**
```
Admin saved max loan days: 21
LoanService max loan days: 21
Same object? true
```

## Latihan 2 – Singleton: double-checked locking (⭐⭐)
**Pattern:** Singleton (thread safety)
**Tujuan:** Membuat singleton yang aman untuk thread tetapi tidak mengunci di setiap panggilan.
**Soal:** Versi `synchronized getInstance()` aman, tetapi setiap panggilan ikut mengambil lock, padahal setelah objek dibuat lock tidak diperlukan lagi. Buat `DclConfig` dengan teknik double-checked locking, lalu jalankan 100 thread bersamaan dan tunjukkan bahwa objek hanya dibuat satu kali.
**Batasan:** Field instance harus `volatile`; jangan memakai Holder atau enum (itu dibahas di materi).
**Petunjuk:**
1. Cek `instance == null` di luar `synchronized`; hanya jika null, masuk blok `synchronized` dan cek ulang.
2. Salin pola `uji(...)` dari `ThreadSafetyDemo` untuk menjalankan 100 thread.
**Output yang diharapkan:**
```
DclConfig objects created: 1
```

## Latihan 3 – Factory Method: kanal SMS (⭐)
**Pattern:** Factory Method
**Tujuan:** Menambah kanal pengiriman baru tanpa mengedit class lama.
**Soal:** Perpustakaan ingin mengirim pengingat lewat SMS. Tambahkan `SmsSender` dan `SmsReminder` ke package `latihan.latihan3`, lalu buat demo yang mengirim pengingat ke Budi lewat Email, WhatsApp, Telegram, dan SMS.
**Batasan:** Tidak boleh mengedit class apa pun di package `factorymethod`.
**Petunjuk:**
1. `SmsSender implements factorymethod.Sender` dan cetak `[SMS to <telepon>] <pesan>`.
2. `SmsReminder extends factorymethod.Reminder`, `create()` mengembalikan `new SmsSender()`.
**Output yang diharapkan:**
```
[Email to budi@mail.com] Due tomorrow
[WhatsApp to 0812-1111] Due tomorrow
[Telegram to @budi] Due tomorrow
[SMS to 0812-1111] Due tomorrow
```

## Latihan 4 – Builder: batas perpanjangan (⭐⭐)
**Pattern:** Builder
**Tujuan:** Menambah aturan baru pada builder sambil menjaga satu tempat validasi.
**Soal:** Perpustakaan membatasi perpanjangan pinjaman: field baru `maxRenewals` (default 0, hanya boleh 0 sampai 3). Tambahkan method `.maxRenewals(int)` pada `BookLoanBuilder`, validasi di `build()`, dan tampilkan nilainya di `toString()`.
**Batasan:** Tidak boleh menambah setter di produk; validasi tetap di satu tempat, yaitu `build()`.
**Petunjuk:**
1. Salin `builder.BookLoan` dan `builder.BookLoanBuilder` ke package `latihan.latihan4`, tambah field `maxRenewals` di produk dan di builder.
2. Demo: pinjaman seperti `BuilderDemo` + `.maxRenewals(2)` (valid), lalu `.maxRenewals(5)` (ditolak).
**Output yang diharapkan:**
```
Budi borrows "Clean Code" for 14 days, notify via whatsapp, reminder true, note: Return at desk 2, renewals 2
Rejected: maxRenewals must be between 0 and 3
```

## Latihan 5 – Kenali strukturnya (⭐⭐, tertulis)
**Pattern:** Simple Factory vs Factory Method (mengenali struktur)
**Tujuan:** Menentukan pattern dari struktur kode, bukan dari nama class.
**Soal:** Tentukan pattern dari 3 potongan kode berikut berdasarkan **struktur**, bukan nama class. Tulis jawabanmu beserta alasannya di file teks / kertas.
**Petunjuk:** Perhatikan: siapa yang memutuskan class yang dibuat, apakah ada subclass, dan apa yang berubah saat tipe baru ditambahkan.

```java
// Potongan A
class NotifFactory {
    static Notif create(String tipe) {
        switch (tipe) {
            case "push": return new PushNotif();
            case "sms": return new SmsNotif();
            default: throw new IllegalArgumentException();
        }
    }
}

// Potongan B
abstract class Dialog {
    abstract Button createButton();
    void render() { createButton().draw(); }
}
class WindowsDialog extends Dialog {
    Button createButton() { return new WindowsButton(); }
}

// Potongan C
class PdfFactory {
    Pdf buat() { return new Pdf(); }
}
```

**Output yang diharapkan:** tidak ada (jawaban tertulis: nama pattern + alasan untuk A, B, dan C).
