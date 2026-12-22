# Plan: Proyek Pendukung Materi Minggu 10 – Creational Design Patterns

> Pattern: **Singleton**, **Factory Method** (didahului Simple Factory), **Builder**.
> Status: **SELESAI** (21 Des 2026). Seluruh tugas T01–T45 dikerjakan dan repository di-push ke https://github.com/adammb86/minggu10-ccdp.
> Plan ini ditulis sebagai **spesifikasi lengkap** agar bisa dikerjakan oleh model AI yang lebih murah tanpa perlu menebak.

---

## 0. Cara Memakai Plan Ini (WAJIB dibaca AI pelaksana)

### 0.1 Aturan kerja
1. Baca **seluruh** plan sebelum menulis file apa pun.
2. Kerjakan tugas di **bagian 17** secara berurutan. Jangan melompat dan jangan menggabungkan tugas.
3. Setelah setiap tugas, jalankan perintah di kolom "Cek" tugas tersebut. **Jangan lanjut** sebelum hasilnya sesuai.
4. Nama package, class, method, field, dan **string output harus sama persis** dengan plan, karakter demi karakter (huruf besar/kecil, spasi, tanda baca).
5. Jangan menambah class, method publik, fitur, library, atau file yang tidak disebut di plan.
6. Jika plan berbeda dengan slide, **ikuti plan**.
7. Jika ada yang tidak jelas, bertentangan, atau perintah gagal 3 kali berturut-turut: **BERHENTI** dan laporkan ke user. Jangan menebak.
8. Jangan membuka, mengubah, memindahkan, atau menghapus file materi `10_Creational_Design_Patterns_-_Singleton_Factory_Method_Builder.md`.
9. Jangan membuat konten apa pun dari slide 44–48 (*Self Reflection*, Case 1–4). Itu pekerjaan rumah mahasiswa.
10. Jangan menjalankan `git push`, `gh repo create`, atau perintah yang mengubah GitHub sebelum titik **STOP 2** disetujui user.

### 0.2 Titik STOP (harus bertanya ke user)
| Titik | Kapan | Yang ditanyakan / diminta |
| --- | --- | --- |
| **STOP 1** | Sebelum tugas T40 (git) | Minta user menjalankan `gh auth login` sendiri (interaktif), lalu minta nama & email untuk `git config` |
| **STOP 2** | Sebelum tugas T43 (push) | Tampilkan hasil `git log --oneline` dan `git ls-files`, lalu minta persetujuan untuk membuat repository dan push |

### 0.3 Definisi "selesai"
Sebuah tugas selesai hanya jika: file yang disebut sudah ada, `tools/verify.sh <proyek>` mencetak `SEMUA LULUS` (untuk tugas kode), dan tidak ada file lain yang ikut berubah.

---

## 1. Tujuan & Ruang Lingkup

1. Membuat ulang contoh slide (kasus **Perpustakaan**) dalam proyek Java yang bisa dijalankan, lengkap dengan versi *before* dan *after*.
2. Membuat **satu proyek terpisah per pattern** dengan **domain lain** (klinik, toko online, hotel) dan **tiga proyek contoh tambahan tanpa latihan** (logger, ekspedisi, pizza).
3. Setiap proyek punya `README.md` berisi **urutan pembuatan class langkah demi langkah** agar mahasiswa bisa membuat ulang proyek dari nol.
4. README induk berisi **alur belajar Minggu 10**.
5. Setiap proyek punya **latihan** (`LATIHAN.md`) dan **kunci jawaban** (`KUNCI_JAWABAN.md` + kode solusi yang bisa dijalankan).
6. Semua proyek, `PLAN.md`, dan kunci jawaban latihan di-push ke **satu** repository GitHub.

Ruang lingkup materi: slide 1–42 saja.

---

## 2. Keputusan Final

Semua keputusan sudah ditetapkan. AI pelaksana **tidak perlu** bertanya lagi kecuali di titik STOP.

| No | Hal | Keputusan |
| --- | --- | --- |
| 1 | Nama repository | `minggu10-ccdp` |
| 2 | Visibilitas | public |
| 3 | Jumlah repository | 1 repository untuk 7 proyek |
| 4 | File materi `.md` | **Tidak di-push** (masuk `.gitignore`) |
| 5 | `PLAN.md` (lama: `plan.md`) | **Di-push**, tetapi bagian 14.2–14.5 hanya memuat tabel judul latihan; detail solusi pindah ke `tools/spec-latihan-rinci.md` (tidak di-push) |
| 6 | Folder `tools/` | **Tidak di-push** (alat verifikasi lokal; masuk `.gitignore`) |
| 7 | Kunci jawaban | **Di-push** di branch `main`, folder yang sama dengan proyek; `LATIHAN.md` diberi peringatan agar dikerjakan dulu |
| 8 | JDK proyek di IntelliJ | Temurin 25, dengan *language level* 17 |
| 9 | JDK untuk verifikasi terminal | JBR bawaan IntelliJ: `javac --release 17` |
| 10 | Build system | IntelliJ (tanpa Maven/Gradle), tanpa library eksternal, tanpa JUnit |

---

## 3. Lingkungan (hasil pengecekan 21 Des 2026)

| Item | Status |
| --- | --- |
| Sistem operasi | macOS, shell `zsh`, `bash` 3.2 tersedia |
| JDK sistem | **Tidak ada** (`java` di PATH hanya stub macOS) |
| JBR IntelliJ | `/Applications/IntelliJ IDEA.app/Contents/jbr/Contents/Home` (OpenJDK 25), `javac --release 17` **sudah diuji berhasil** |
| IntelliJ IDEA | 2026.3.2 |
| git | 2.54.0, `user.name` global belum diatur |
| gh | 2.108.0, belum login |

Perintah agar `java`/`javac` tersedia di terminal:
```bash
export JAVA_HOME="/Applications/IntelliJ IDEA.app/Contents/jbr/Contents/Home"
export PATH="$JAVA_HOME/bin:$PATH"
```

---

## 4. Aturan Kode (berlaku di semua proyek)

1. Satu class/interface/enum per file, **semuanya `public`**, dengan deklarasi `package` yang sesuai folder.
2. `Main.java` ada di `src/` **tanpa package** (default package), dengan `public static void main(String[] args) throws Exception`.
3. Semua class demo punya `public static void main(String[] args)` (tambahkan `throws Exception` jika perlu) dan bisa dijalankan sendiri.
4. Hanya sintaks yang valid di **Java 17**. Jangan pakai `record`, `var`, `switch` dengan panah (`->`), *text block*, *pattern matching*, atau *compact source file*. Gunakan `switch` klasik `case "x": return ...;` seperti di slide.
5. Field selalu `private`. Getter memakai `getX()`, atau `isX()` untuk boolean.
6. Indentasi 4 spasi, kurung kurawal di baris yang sama.
7. Output hanya lewat `System.out.println`. Semua string output **ASCII saja** (tanpa emoji atau simbol khusus).
8. Error validasi dilempar sebagai exception dengan pesan persis seperti plan; class demo menangkapnya dan mencetak sesuai format plan.
9. Komentar hanya untuk menandai elemen pattern, format `// (1) constructor private`. Tidak ada komentar lain.
10. Encoding file UTF-8, akhir baris LF.
11. Builder ditulis sebagai **class terpisah** (bukan inner class) agar sesuai diagram class yang berelasi `uses`; constructor produk tidak public (package-private, hanya Builder di package yang sama yang memakainya).

---

## 5. Struktur Repository, File IntelliJ, `.gitignore`

### 5.1 Struktur akhir
```
minggu10-ccdp/
├── .gitignore
├── README.md                              # README induk + Alur Belajar Minggu 10
├── PLAN.md                                # di-push (spesifikasi & catatan eksekusi)
├── 10_Creational_..._Builder.md           # lokal, tidak di-push
├── tools/                                 # lokal, tidak di-push
│   ├── verify.sh
│   ├── spec-latihan-rinci.md              # detail kunci jawaban latihan (pengganti 14.2–14.5)
│   └── expected/<folder-proyek>/<NamaClassLengkap>.txt | .pattern
├── 01-ccdp-week10-creational/
│   ├── README.md
│   ├── LATIHAN.md
│   ├── KUNCI_JAWABAN.md
│   ├── 01-ccdp-week10-creational.iml
│   ├── .idea/misc.xml
│   ├── .idea/modules.xml
│   └── src/ ...                           # termasuk src/kuncijawaban/latihanN/
├── 02-singleton-antrean-klinik/           # isi dengan pola yang sama
├── 03-factorymethod-pembayaran/
├── 04-builder-reservasi-hotel/
├── 05-singleton-logger-aplikasi/          # contoh tambahan, tanpa latihan
├── 06-factorymethod-ekspedisi-kurir/
└── 07-builder-pizza-pesanan/
```

### 5.2 File IntelliJ per proyek (ganti `NAMA` dengan nama folder proyek)
`NAMA/NAMA.iml`
```xml
<?xml version="1.0" encoding="UTF-8"?>
<module type="JAVA_MODULE" version="4">
  <component name="NewModuleRootManager" inherit-compiler-output="true">
    <exclude-output />
    <content url="file://$MODULE_DIR$">
      <sourceFolder url="file://$MODULE_DIR$/src" isTestSource="false" />
    </content>
    <orderEntry type="inheritedJdk" />
    <orderEntry type="sourceFolder" forTests="false" />
  </component>
</module>
```
`NAMA/.idea/misc.xml`
```xml
<?xml version="1.0" encoding="UTF-8"?>
<project version="4">
  <component name="ProjectRootManager" version="2" languageLevel="JDK_17" default="true" project-jdk-name="temurin-25" project-jdk-type="JavaSDK">
    <output url="file://$PROJECT_DIR$/out" />
  </component>
</project>
```
`NAMA/.idea/modules.xml`
```xml
<?xml version="1.0" encoding="UTF-8"?>
<project version="4">
  <component name="ProjectModuleManager">
    <modules>
      <module fileurl="file://$PROJECT_DIR$/NAMA.iml" filepath="$PROJECT_DIR$/NAMA.iml" />
    </modules>
  </component>
</project>
```
Jangan membuat file `.idea` lain (mis. `workspace.xml`).

### 5.3 `.gitignore` (root)
```gitignore
# Dokumen & alat lokal (tidak diunggah)
10_Creational_Design_Patterns_-_Singleton_Factory_Method_Builder.md
tools/

# IntelliJ
.idea/workspace.xml
.idea/tasks.xml
.idea/usage.statistics.xml
.idea/shelf/
.idea/dictionaries/

# Output kompilasi
out/
*.class

# OS
.DS_Store
```

---

## 6. Alat Verifikasi (`tools/verify.sh`)

### 6.1 Cara kerja
- Untuk setiap proyek: kompilasi semua `src/**/*.java` dengan `javac --release 17`, jalankan `Main` (cukup exit code 0), lalu jalankan setiap class yang punya file expected.
- `tools/expected/<folder-proyek>/<nama.class.Lengkap>.txt` dibandingkan **persis** dengan output (pakai `diff`).
- `tools/expected/<folder-proyek>/<nama.class.Lengkap>.pattern` berisi satu *regex* (ERE) per baris, untuk output yang hasilnya acak. Karakter regex `( ) [ ] . * + ? |` di bagian yang harus sama persis **wajib di-escape** dengan `\`.
- Setiap file expected diakhiri **tepat satu** baris baru.
- Skrip sudah **diuji berhasil** di macOS (bash 3.2).

### 6.2 Isi `tools/verify.sh` (salin persis, lalu `chmod +x tools/verify.sh`)
```bash
#!/usr/bin/env bash
# Pemakaian: tools/verify.sh [folder-proyek ...]   (tanpa argumen = semua proyek)
set -u
ROOT="$(cd "$(dirname "$0")/.." && pwd)"
if ! javac -version >/dev/null 2>&1; then
  export JAVA_HOME="/Applications/IntelliJ IDEA.app/Contents/jbr/Contents/Home"
  export PATH="$JAVA_HOME/bin:$PATH"
fi
if [ $# -gt 0 ]; then PROJECTS=("$@"); else
  PROJECTS=(01-ccdp-week10-creational 02-singleton-antrean-klinik 03-factorymethod-pembayaran 04-builder-reservasi-hotel 05-singleton-logger-aplikasi 06-factorymethod-ekspedisi-kurir 07-builder-pizza-pesanan)
fi
FAIL=0
for P in "${PROJECTS[@]}"; do
  echo "## $P"
  OUT="$(mktemp -d)"
  if ! javac --release 17 -encoding UTF-8 -d "$OUT" $(find "$ROOT/$P/src" -name "*.java"); then
    echo "COMPILE FAIL $P"; FAIL=1; rm -rf "$OUT"; continue
  fi
  if [ -f "$ROOT/$P/src/Main.java" ]; then
    if java -cp "$OUT" Main >/dev/null 2>&1; then echo "OK      Main (exit 0)"; else echo "FAIL    Main (exit != 0)"; FAIL=1; fi
  fi
  for EXP in "$ROOT/tools/expected/$P"/*; do
    [ -e "$EXP" ] || continue
    NAME="$(basename "$EXP")"; CLASS="${NAME%.*}"; KIND="${NAME##*.}"
    ACTUAL="$(java -cp "$OUT" "$CLASS" 2>&1)"; CODE=$?
    if [ $CODE -ne 0 ]; then echo "FAIL    $CLASS (exit $CODE)"; printf '%s\n' "$ACTUAL"; FAIL=1; continue; fi
    if [ "$KIND" = "txt" ]; then
      if diff <(printf '%s\n' "$ACTUAL") "$EXP" >/dev/null; then echo "OK      $CLASS"
      else echo "DIFF    $CLASS (< actual, > expected)"; diff <(printf '%s\n' "$ACTUAL") "$EXP"; FAIL=1; fi
    else
      OKP=1
      if [ "$(printf '%s\n' "$ACTUAL" | wc -l)" -ne "$(wc -l < "$EXP")" ]; then OKP=0
      else
        while IFS= read -r A <&3 && IFS= read -r R <&4; do
          printf '%s\n' "$A" | grep -Eq "^${R}\$" || OKP=0
        done 3< <(printf '%s\n' "$ACTUAL") 4< "$EXP"
      fi
      if [ $OKP -eq 1 ]; then echo "OK      $CLASS (pattern)"; else echo "DIFF    $CLASS (pattern)"; printf '%s\n' "$ACTUAL"; FAIL=1; fi
    fi
  done
  rm -rf "$OUT"
done
[ $FAIL -eq 0 ] && echo "SEMUA LULUS" || echo "ADA YANG GAGAL"
exit $FAIL
```

### 6.3 Isi file expected
Isi setiap file expected adalah **blok "Output" pada spesifikasi class demo** di bagian 7–10, atau di `tools/spec-latihan-rinci.md` untuk demo latihan, disalin apa adanya. Nama file = nama class lengkap + `.txt` (atau `.pattern` jika disebut). Contoh: `tools/expected/01-ccdp-week10-creational/singleton.before.BeforeSingletonDemo.txt`.

---

## 7. Proyek 1 – `01-ccdp-week10-creational` (Perpustakaan, sesuai slide)

### 7.1 Struktur `src/`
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
│   │                 Reminder, EmailReminder, WhatsappReminder, TelegramReminder, FactoryMethodDemo
│   ├── before/       LibraryServiceBefore, BeforeFactoryDemo
│   └── simplefactory/ SenderFactory, ReminderService, SimpleFactoryDemo
├── builder/          BookLoan, BookLoanBuilder, BuilderDemo
│   └── before/       BookLoan, BeforeBuilderDemo
└── kuncijawaban/     latihan1..latihan4 (bagian 14.2)
```

### 7.2 Spesifikasi class

#### `model`
| Class | Spesifikasi |
| --- | --- |
| `Buku` | Field `String judul`, `int harga`. Constructor `Buku(String judul, int harga)`. Getter `getJudul()`, `getHarga()` |
| `Anggota` | Field `String nama, email, telepon, chatId`. Constructor `Anggota(String nama, String email, String telepon)` mengisi `chatId = "@" + nama.toLowerCase()`. Constructor `Anggota(String nama, String email, String telepon, String chatId)`. Getter keempat field |

Data contoh yang dipakai semua demo: `new Anggota("Budi", "budi@mail.com", "0812-1111")`, `new Buku("Clean Code", 10000)`.

#### `singleton.before`
| Class | Spesifikasi |
| --- | --- |
| `LibraryConfig` | `private double fineRate = 0.01;` constructor `public LibraryConfig() { }`, `getFineRate()`, `setFineRate(double r)` |
| `AdminPage` | Field `private final LibraryConfig config = new LibraryConfig();` Method `public void ubahFineRate(double r)`: set lalu cetak `"Admin saved fine rate: " + config.getFineRate()` |
| `LateFeeCalculator` | Field sama seperti `AdminPage`. `public double hitung(Buku buku, int hariTerlambat)` mengembalikan `buku.getHarga() * config.getFineRate() * hariTerlambat` (urutan perkalian persis begini) |
| `ReportService` | Field sama. `public void cetak()` mencetak `"Report shows fine rate: " + config.getFineRate()` |
| `BeforeSingletonDemo` | `new AdminPage().ubahFineRate(0.02)`; `fee = new LateFeeCalculator().hitung(buku, 2)`; cetak `"Fee for Rp" + buku.getHarga() + ", 2 days late: " + fee`; `new ReportService().cetak()` |

Output `singleton.before.BeforeSingletonDemo`:
```
Admin saved fine rate: 0.02
Fee for Rp10000, 2 days late: 200.0
Report shows fine rate: 0.01
```

#### `singleton.after`
| Class | Spesifikasi |
| --- | --- |
| `LibraryConfig` | Versi lazy slide 10 dengan penanda: `// (1) constructor private` -> `private LibraryConfig() { }`; `// (2) satu field static` -> `private static LibraryConfig instance;`; `// (3) satu pintu akses` -> `public static LibraryConfig getInstance()`; `// (4) dibuat saat pertama dipakai` -> `if (instance == null) instance = new LibraryConfig();`. Plus `fineRate`, getter, setter |
| `AdminPage`, `LateFeeCalculator`, `ReportService` | Sama dengan versi before, tetapi field-nya `private final LibraryConfig config = LibraryConfig.getInstance();` |
| `AfterSingletonDemo` | Sama dengan before, ditambah baris terakhir `"Same object? " + (LibraryConfig.getInstance() == LibraryConfig.getInstance())` |

Output `singleton.after.AfterSingletonDemo`:
```
Admin saved fine rate: 0.02
Fee for Rp10000, 2 days late: 400.0
Report shows fine rate: 0.02
Same object? true
```

#### `singleton.cookies` (contoh dosen, slide 11–12)
| Class | Spesifikasi |
| --- | --- |
| `Cookies` | `private static Cookies cookies;` `private Cookies()` mencetak `"Cookies object created"`. `public static synchronized Cookies getCookies()` dengan null check. `public void lakukanSesuatu()` mencetak `"Cookies is doing something"` |
| `CookiesDemo` | `c1 = getCookies(); c1.lakukanSesuatu(); c2 = getCookies(); c2.lakukanSesuatu();` lalu cetak `"Same object? " + (c1 == c2)` |

Output `singleton.cookies.CookiesDemo`:
```
Cookies object created
Cookies is doing something
Cookies is doing something
Same object? true
```

#### `singleton.threadsafety` (slide 14)
| Class | Spesifikasi |
| --- | --- |
| `InstanceCounter` | `public static final AtomicInteger LAZY, SYNC, HOLDER, ENUM` (masing-masing `new AtomicInteger()`). Dipisah dari enum karena constructor enum **tidak boleh** mengakses field static miliknya sendiri |
| `LazyConfig` | Lazy tanpa `synchronized`. Constructor private: `InstanceCounter.LAZY.incrementAndGet();` lalu `Thread.sleep(10)` (dalam try/catch `InterruptedException` -> `Thread.currentThread().interrupt()`); jeda ini memperbesar peluang race. `getFineRate()` mengembalikan `0.01` |
| `SynchronizedConfig` | Sama, tetapi `public static synchronized getInstance()` dan menaikkan `SYNC` |
| `HolderConfig` | `private static class Holder { static final HolderConfig INSTANCE = new HolderConfig(); }`, constructor menaikkan `HOLDER` (tanpa sleep) |
| `EnumConfig` | `public enum EnumConfig { INSTANCE; ... }`, constructor menaikkan `ENUM`, method `getFineRate()` |
| `ThreadSafetyDemo` | `main(...) throws InterruptedException`, memakai method bantu di bawah |

```java
private static void uji(String nama, Runnable panggil, AtomicInteger counter, String catatan) throws InterruptedException {
    CountDownLatch mulai = new CountDownLatch(1);
    Thread[] threads = new Thread[100];
    for (int i = 0; i < threads.length; i++) {
        threads[i] = new Thread(() -> {
            try {
                mulai.await();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            panggil.run();
        });
        threads[i].start();
    }
    mulai.countDown();
    for (Thread t : threads) {
        t.join();
    }
    System.out.println(nama + " objects created: " + counter.get() + catatan);
}
```
Dipanggil berurutan: `uji("LazyConfig", () -> LazyConfig.getInstance(), InstanceCounter.LAZY, " (may differ each run)")`, lalu `SynchronizedConfig`, `HolderConfig`, `EnumConfig` (untuk enum: `() -> EnumConfig.INSTANCE.getFineRate()`) dengan `catatan = ""`.

Output `singleton.threadsafety.ThreadSafetyDemo` -> file **`.pattern`**:
```
LazyConfig objects created: [0-9]+ \(may differ each run\)
SynchronizedConfig objects created: 1
HolderConfig objects created: 1
EnumConfig objects created: 1
```

#### `factorymethod` – product
| Class | Spesifikasi |
| --- | --- |
| `Sender` | `public interface Sender { void kirim(Anggota anggota, String pesan); }` |
| `EmailSender` | Mencetak `"[Email to " + anggota.getEmail() + "] " + pesan` |
| `WhatsappSender` | Mencetak `"[WhatsApp to " + anggota.getTelepon() + "] " + pesan` |
| `TelegramSender` | Mencetak `"[Telegram to " + anggota.getChatId() + "] " + pesan` |

#### `factorymethod.before` (slide 1, 19)
| Class | Spesifikasi |
| --- | --- |
| `LibraryServiceBefore` | Tiga method, masing-masing berisi if/else yang **sama** (sengaja disalin): `if (kanal.equals("email")) new EmailSender().kirim(a, msg); else if (kanal.equals("whatsapp")) new WhatsappSender()...; else if (kanal.equals("telegram")) new TelegramSender()...;` **tanpa `else`** (kanal salah = diam-diam tidak terkirim, sesuai slide 19). Method: `kirimPengingat(Anggota a, String kanal, String msg)`; `pinjam(Anggota a, Buku b, String kanal)` dengan `msg = "Borrowed: " + b.getJudul()`; `kembalikan(Anggota a, Buku b, String kanal)` dengan `msg = "Returned: " + b.getJudul()` |
| `BeforeFactoryDemo` | `s.kirimPengingat(budi, "email", "Due tomorrow"); s.pinjam(budi, cleanCode, "whatsapp"); s.kembalikan(budi, cleanCode, "telegram");` |

Output `factorymethod.before.BeforeFactoryDemo`:
```
[Email to budi@mail.com] Due tomorrow
[WhatsApp to 0812-1111] Borrowed: Clean Code
[Telegram to @budi] Returned: Clean Code
```

#### `factorymethod.simplefactory` (slide 20)
| Class | Spesifikasi |
| --- | --- |
| `SenderFactory` | `public static Sender create(String kanal)` dengan `switch` klasik: `"email"`, `"whatsapp"`, `"telegram"`; `default: throw new IllegalArgumentException("unknown channel: " + kanal);` |
| `ReminderService` | `public void remind(Anggota a, String kanal)` -> `SenderFactory.create(kanal).kirim(a, "Due tomorrow");` |
| `SimpleFactoryDemo` | `remind` untuk `"email"`, `"whatsapp"`, `"telegram"`, lalu `remind(budi, "emial")` dalam try/catch `IllegalArgumentException` yang mencetak `"Error: " + e.getMessage()` |

Output `factorymethod.simplefactory.SimpleFactoryDemo`:
```
[Email to budi@mail.com] Due tomorrow
[WhatsApp to 0812-1111] Due tomorrow
[Telegram to @budi] Due tomorrow
Error: unknown channel: emial
```

#### `factorymethod` – creator (slide 22–25)
| Class | Spesifikasi |
| --- | --- |
| `Reminder` | `public abstract class Reminder`: `protected abstract Sender create();` `public void remind(Anggota a) { remind(a, "Due tomorrow"); }` `public void remind(Anggota a, String pesan) { create().kirim(a, pesan); }` |
| `EmailReminder` | `extends Reminder`, `create()` mengembalikan `new EmailSender()` |
| `WhatsappReminder` | mengembalikan `new WhatsappSender()` |
| `TelegramReminder` | mengembalikan `new TelegramSender()` |
| `FactoryMethodDemo` | `Reminder[] reminders = { new EmailReminder(), new WhatsappReminder(), new TelegramReminder() };` loop `remind(budi)`; lalu `new EmailReminder().remind(budi, "Buku Anda sudah jatuh tempo");` |

Output `factorymethod.FactoryMethodDemo`:
```
[Email to budi@mail.com] Due tomorrow
[WhatsApp to 0812-1111] Due tomorrow
[Telegram to @budi] Due tomorrow
[Email to budi@mail.com] Buku Anda sudah jatuh tempo
```

#### `builder.before` (slide 30)
| Class | Spesifikasi |
| --- | --- |
| `BookLoan` | Constructor publik `BookLoan(Anggota anggota, Buku buku, int days, String kanal, String note, boolean reminder, boolean sms)`. `toString()` = `anggota.getNama() + " borrows \"" + buku.getJudul() + "\" for " + days + " days, notify via " + kanal + ", reminder " + reminder + ", sms " + sms` |
| `BeforeBuilderDemo` | Cetak `"Intended: reminder true, sms false"`; buat `new BookLoan(budi, cleanCode, 14, "email", null, false, true)` (sengaja tertukar) dan cetak; cetak `"Oops: reminder and sms were swapped, but it still compiles."` |

Output `builder.before.BeforeBuilderDemo`:
```
Intended: reminder true, sms false
Budi borrows "Clean Code" for 14 days, notify via email, reminder false, sms true
Oops: reminder and sms were swapped, but it still compiles.
```

#### `builder` (slide 31–33)
| Bagian | Spesifikasi |
| --- | --- |
| Produk `BookLoan` | Field `private final`: `Anggota anggota`, `Buku buku`, `int dueInDays`, `String kanal`, `String note`, `boolean reminder`, `boolean sms`. **Tanpa setter.** `// (4) constructor produk tidak public` -> `BookLoan(...)` package-private (hanya `BookLoanBuilder` yang memakainya). Getter semua field. `toString()` = `anggota.getNama() + " borrows \"" + buku.getJudul() + "\" for " + dueInDays + " days, notify via " + kanal + ", reminder " + reminder + ", note: " + note` |
| `BookLoanBuilder` (class terpisah, relasi `uses` ke `BookLoan`) | `// (1) nilai wajib di constructor Builder` -> field `private final Anggota anggota; private final Buku buku;` dan `public BookLoanBuilder(Anggota anggota, Buku buku)`. Field opsional + default: `dueInDays = 7`, `kanal = "email"`, `note = ""`, `reminder = false`, `sms = false`. `// (2) langkah opsional mengembalikan this` -> `dueInDays(int)`, `notifyVia(String)`, `note(String)`, `withReminder()`, `viaSms()` (tipe kembali `BookLoanBuilder`). `// (3) build() memeriksa dulu` -> `if (dueInDays <= 0) throw new IllegalStateException("dueInDays must be more than 0"); return new BookLoan(anggota, buku, dueInDays, kanal, note, reminder, sms);` |
| `BuilderDemo` | Cetak `new BookLoanBuilder(budi, cleanCode).dueInDays(14).notifyVia("whatsapp").note("Return at desk 2").withReminder().build()`; lalu try `new BookLoanBuilder(budi, cleanCode).dueInDays(0).build()` dan catch `IllegalStateException` -> cetak `"Rejected: " + e.getMessage()` |

Output `builder.BuilderDemo`:
```
Budi borrows "Clean Code" for 14 days, notify via whatsapp, reminder true, note: Return at desk 2
Rejected: dueInDays must be more than 0
```

#### `Main` (default package)
Untuk setiap demo berikut, secara berurutan: cetak judul, panggil `XxxDemo.main(new String[0])`, lalu cetak baris kosong.
| Judul | Demo |
| --- | --- |
| `=== Singleton: before ===` | `singleton.before.BeforeSingletonDemo` |
| `=== Singleton: after ===` | `singleton.after.AfterSingletonDemo` |
| `=== Singleton: Cookies ===` | `singleton.cookies.CookiesDemo` |
| `=== Singleton: thread safety ===` | `singleton.threadsafety.ThreadSafetyDemo` |
| `=== Factory Method: before ===` | `factorymethod.before.BeforeFactoryDemo` |
| `=== Factory Method: simple factory ===` | `factorymethod.simplefactory.SimpleFactoryDemo` |
| `=== Factory Method ===` | `factorymethod.FactoryMethodDemo` |
| `=== Builder: before ===` | `builder.before.BeforeBuilderDemo` |
| `=== Builder ===` | `builder.BuilderDemo` |

### 7.3 Urutan pembuatan class (dipakai di README, bagian 15.4)
| Langkah | File | Inti | Checkpoint |
| --- | --- | --- | --- |
| A1 | Proyek baru di IntelliJ | Bagian 15.4 "Persiapan" | Proyek terbuka tanpa error |
| A2 | `model/Buku` | | – |
| A3 | `model/Anggota` | | – |
| B1 | `singleton/before/LibraryConfig` | Constructor public | – |
| B2 | `LateFeeCalculator`, `ReportService`, `AdminPage` (before) | Masing-masing `new LibraryConfig()` | – |
| B3 | `BeforeSingletonDemo` | | Output fee 200.0, report 0.01 (bug) |
| B4 | `singleton/after/LibraryConfig` | 4 langkah slide 13 | Tulis `new LibraryConfig()` di class lain -> compile error, lalu hapus |
| B5 | 3 client (after) + `AfterSingletonDemo` | `getInstance()` | fee 400.0, `Same object? true` |
| B6 | `Cookies` -> `CookiesDemo` | | Objek sama |
| B7 | `InstanceCounter` -> `LazyConfig` -> `SynchronizedConfig` -> `HolderConfig` -> `EnumConfig` | | – |
| B8 | `ThreadSafetyDemo` | | Lazy bisa > 1, lainnya 1 |
| C1 | `Sender` | Product dibuat pertama karena semua bergantung padanya | – |
| C2 | `EmailSender`, `WhatsappSender` | | – |
| C3 | `before/LibraryServiceBefore` (email & whatsapp saja) -> `BeforeFactoryDemo` (2 baris pertama) | | 2 kanal jalan |
| C4 | **Simulasi kebutuhan baru:** `TelegramSender` + tambah cabang telegram di **3 method** + baris ke-3 demo | Hitung: 1 file baru, 3 method diedit | Output final |
| C5 | `SenderFactory` -> `ReminderService` -> `SimpleFactoryDemo` | | 3 kanal + error typo |
| C6 | `Reminder` | Abstract creator | – |
| C7 | `EmailReminder`, `WhatsappReminder` -> `FactoryMethodDemo` (tanpa telegram dulu) | | 2 baris + baris overload |
| C8 | **Simulasi kebutuhan baru:** `TelegramReminder` + tambah ke array | 0 class lama diedit | Output final |
| D1 | `builder/before/BookLoan` -> `BeforeBuilderDemo` | | Tertukar tapi compile |
| D2 | `builder/BookLoan`: field final + constructor tidak public + getter + `toString` | – |
| D3 | `builder/BookLoanBuilder` (class terpisah): wajib -> opsional -> method `return this` -> `build()` | – |
| D4 | `BuilderDemo` | | Output slide 33 |
| E1 | `Main` | | Semua demo tampil |

Catatan: file akhir adalah versi lengkap (3 kanal). Langkah C3/C7 di README menjelaskan versi sementara dalam teks, lalu C4/C8 menunjukkan potongan yang ditambahkan.

---

## 8. Proyek 2 – `02-singleton-antrean-klinik` (Singleton, domain klinik)

**Kasus:** Beberapa loket pendaftaran dan satu papan display harus memakai **satu** penomoran antrean. Jika setiap loket membuat penomoran sendiri, dua pasien mendapat nomor yang sama.

| Elemen Singleton | Class |
| --- | --- |
| Singleton | `after.PenomoranAntrean` |
| Client | `LoketPendaftaran`, `PapanDisplay` |

### 8.1 Struktur `src/`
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

### 8.2 Spesifikasi class
| Class | Spesifikasi |
| --- | --- |
| `model.Pasien` | Field `String nama`, constructor, `getNama()` |
| `before.PenomoranAntrean` | Constructor public. `private int nomor = 0;` `public String ambilNomor()` -> `nomor++` lalu `String.format("A-%03d", nomor)`. `public String nomorTerakhir()` -> `"belum ada"` jika `nomor == 0`, selain itu `String.format("A-%03d", nomor)` |
| `before.LoketPendaftaran` | Constructor `LoketPendaftaran(String nama)`. Field `private final PenomoranAntrean penomoran = new PenomoranAntrean();` `public String daftar(Pasien p)`: ambil nomor, cetak `"Loket " + nama + ": " + p.getNama() + " mendapat nomor " + nomor`, kembalikan nomor |
| `before.PapanDisplay` | Field `new PenomoranAntrean()`. `public void tampilkan()` mencetak `"Papan display: nomor terakhir " + penomoran.nomorTerakhir()` |
| `before.BeforeDemo` | `loketA = new LoketPendaftaran("A")`, `loketB = new LoketPendaftaran("B")`. `nA = loketA.daftar(Andi)`, `nB = loketB.daftar(Budi)`, `loketA.daftar(Citra)`, `new PapanDisplay().tampilkan()`, lalu jika `nA.equals(nB)` cetak `"Bug: Andi dan Budi mendapat nomor yang sama!"` |
| `after.PenomoranAntrean` | `// (1)` constructor private; `// (2)(4)` `private static class Holder { static final PenomoranAntrean INSTANCE = new PenomoranAntrean(); }`; `// (3)` `public static PenomoranAntrean getInstance()`. `ambilNomor()` dan `nomorTerakhir()` **`synchronized`**, isinya sama dengan versi before |
| `after.LoketPendaftaran`, `after.PapanDisplay` | Sama dengan before, tetapi field `= PenomoranAntrean.getInstance();` |
| `after.AfterDemo` | Sama dengan BeforeDemo tanpa cek bug, ditambah `"Same object? " + (PenomoranAntrean.getInstance() == PenomoranAntrean.getInstance())` |
| `concurrency.ConcurrencyDemo` | 5 thread, masing-masing memanggil `after.PenomoranAntrean.getInstance().ambilNomor()` 20 kali dan menyimpan hasil ke `Collections.synchronizedList(new ArrayList<>())`. Start serentak dengan `CountDownLatch`, `join` semua. Hitung unik dengan `new HashSet<>(list).size()`. Cetak 3 baris (lihat output) |
| `enumversion.PenomoranAntrean` | `public enum PenomoranAntrean { INSTANCE; private final AtomicInteger nomor = new AtomicInteger(); public String ambilNomor() { return String.format("A-%03d", nomor.incrementAndGet()); } }` |
| `enumversion.EnumDemo` | 3 kali cetak `"Enum: " + PenomoranAntrean.INSTANCE.ambilNomor()` |
| `injection.PenomoranAntrean` | Class biasa, **salinan** `before.PenomoranAntrean` (constructor public) |
| `injection.LoketPendaftaran` | Constructor `LoketPendaftaran(String nama, PenomoranAntrean penomoran)`; `daftar` sama |
| `injection.PapanDisplay` | Constructor `PapanDisplay(PenomoranAntrean penomoran)`; `tampilkan` sama |
| `injection.InjectionDemo` | Buat **satu** `PenomoranAntrean` di `main()`, kirim ke loket A, loket B, dan papan. Urutan pendaftaran sama dengan AfterDemo. Baris terakhir: `"Satu objek dibuat di main() lalu dikirim ke semua client"` |
| `Main` | Judul + demo: `=== Before ===` BeforeDemo, `=== After (Singleton) ===` AfterDemo, `=== Concurrency ===` ConcurrencyDemo, `=== Enum ===` EnumDemo, `=== Injection ===` InjectionDemo (format sama dengan Proyek 1) |

Jangan menambah method `reset()` pada Singleton. State yang terbawa antar-demo saat `Main` dijalankan justru menunjukkan biaya Singleton (slide 15).

### 8.3 Output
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

### 8.4 Urutan pembuatan class
| Langkah | File | Checkpoint |
| --- | --- | --- |
| 1 | Persiapan proyek | – |
| 2 | `model/Pasien` | – |
| 3 | `before/PenomoranAntrean` -> `LoketPendaftaran` -> `PapanDisplay` -> `BeforeDemo` | Bug nomor ganda terlihat |
| 4 | `after/PenomoranAntrean` (4 langkah, Holder) | – |
| 5 | `after/LoketPendaftaran` -> `PapanDisplay` -> `AfterDemo` | Nomor berurutan, `Same object? true` |
| 6 | `concurrency/ConcurrencyDemo` | 0 ganda |
| 7 | `enumversion/PenomoranAntrean` -> `EnumDemo` | A-001..A-003 |
| 8 | `injection/*` -> `InjectionDemo` | Hasil sama, dependensi terlihat di constructor |
| 9 | `Main` | Semua demo tampil |

---

## 9. Proyek 3 – `03-factorymethod-pembayaran` (Factory Method, domain toko online)

**Kasus:** Pembayaran lewat Transfer Bank, E-Wallet, Kartu Kredit; belakangan ditambah QRIS.

| Elemen | Class |
| --- | --- |
| Product | `product.PaymentGateway` |
| Concrete Product | `TransferBankGateway`, `EWalletGateway`, `KartuKreditGateway`, `QrisGateway` |
| Creator | `factorymethod.Checkout` |
| Concrete Creator | `TransferBankCheckout`, `EWalletCheckout`, `KartuKreditCheckout`, `QrisCheckout` |

### 9.1 Struktur `src/`
```
src/
├── Main.java
├── model/          Pelanggan, Pesanan
├── product/        PaymentGateway, TransferBankGateway, EWalletGateway, KartuKreditGateway, QrisGateway
├── before/         CheckoutServiceBefore, BeforeDemo
├── simplefactory/  GatewayFactory, SimpleFactoryDemo
├── factorymethod/  Checkout, TransferBankCheckout, EWalletCheckout, KartuKreditCheckout, QrisCheckout, FactoryMethodDemo
└── kuncijawaban/   latihan1, latihan2, latihan4
```

### 9.2 Spesifikasi class
Semua uang bertipe `long`, dihitung dengan bilangan bulat, dan dicetak tanpa pemisah ribuan (mis. `Rp150000`).

| Class | Spesifikasi |
| --- | --- |
| `model.Pelanggan` | Field `nama`, `telepon`, `digitKartu` (String). Constructor 3 argumen + getter |
| `model.Pesanan` | Field `String id`, `Pelanggan pelanggan`, `long total`. Constructor + getter |
| `product.PaymentGateway` | Interface: `String nama();` `long hitungBiayaAdmin(Pesanan p);` `String bayar(Pesanan p);` dan `default String ringkasan(Pesanan p) { return String.format("%-15s Pesanan #%s Rp%d + admin Rp%d -> %s", "[" + nama() + "]", p.getId(), p.getTotal(), hitungBiayaAdmin(p), bayar(p)); }` |
| `TransferBankGateway` | nama `"Transfer Bank"`; admin `4000`; bayar `"menunggu transfer ke VA 8808-" + p.getId().replace("INV-", "")` |
| `EWalletGateway` | nama `"E-Wallet"`; admin `p.getTotal() * 1 / 100`; bayar `"push notifikasi ke " + p.getPelanggan().getTelepon()` |
| `KartuKreditGateway` | nama `"Kartu Kredit"`; admin `p.getTotal() * 3 / 100`; bayar `"otorisasi kartu **** " + p.getPelanggan().getDigitKartu()` |
| `QrisGateway` | nama `"QRIS"`; admin `p.getTotal() * 7 / 1000`; bayar `"tampilkan kode QR"` |
| `before.CheckoutServiceBefore` | Tiga method, masing-masing dengan if/else **sama** (disalin) untuk kunci `"transfer"`, `"ewallet"`, `"kartu"`, `"qris"` yang membuat `new XxxGateway()`: `bayar(Pesanan p, String metode)` mencetak `g.ringkasan(p)`; `refund(Pesanan p, String metode)` mencetak `"[Refund " + g.nama() + "] Pesanan #" + p.getId() + " Rp" + p.getTotal() + " dikembalikan"`; `cetakStruk(Pesanan p, String metode)` mencetak `"[Struk " + g.nama() + "] Pesanan #" + p.getId() + " total Rp" + (p.getTotal() + g.hitungBiayaAdmin(p))`. Kunci tidak dikenal: tidak mencetak apa pun |
| `before.BeforeDemo` | `bayar` untuk 4 kunci (urutan: transfer, ewallet, kartu, qris), lalu `refund(p, "ewallet")`, `cetakStruk(p, "kartu")` |
| `simplefactory.GatewayFactory` | `public static PaymentGateway create(String metode)`, `switch` klasik 4 kunci; `default: throw new IllegalArgumentException("metode tidak dikenal: " + metode);` |
| `simplefactory.SimpleFactoryDemo` | Cetak `GatewayFactory.create(k).ringkasan(p)` untuk 4 kunci, lalu try `create("gopay")` dan catch -> `"Error: " + e.getMessage()` |
| `factorymethod.Checkout` | `public abstract class Checkout { protected abstract PaymentGateway createGateway(); public void prosesPembayaran(Pesanan p) { PaymentGateway g = createGateway(); System.out.println(g.ringkasan(p)); } }` |
| `TransferBankCheckout` dst. | `extends Checkout`, `createGateway()` mengembalikan gateway pasangannya |
| `factorymethod.FactoryMethodDemo` | `Checkout[] daftar = { new TransferBankCheckout(), new EWalletCheckout(), new KartuKreditCheckout(), new QrisCheckout() };` loop `prosesPembayaran(p)` |
| `Main` | `=== Before ===`, `=== Simple Factory ===`, `=== Factory Method ===` (format sama dengan Proyek 1) |

Data contoh: `new Pelanggan("Dewi", "0812-2222", "1234")`, `new Pesanan("INV-001", dewi, 150000)`.

### 9.3 Output
`before.BeforeDemo`
```
[Transfer Bank] Pesanan #INV-001 Rp150000 + admin Rp4000 -> menunggu transfer ke VA 8808-001
[E-Wallet]      Pesanan #INV-001 Rp150000 + admin Rp1500 -> push notifikasi ke 0812-2222
[Kartu Kredit]  Pesanan #INV-001 Rp150000 + admin Rp4500 -> otorisasi kartu **** 1234
[QRIS]          Pesanan #INV-001 Rp150000 + admin Rp1050 -> tampilkan kode QR
[Refund E-Wallet] Pesanan #INV-001 Rp150000 dikembalikan
[Struk Kartu Kredit] Pesanan #INV-001 total Rp154500
```
`simplefactory.SimpleFactoryDemo`
```
[Transfer Bank] Pesanan #INV-001 Rp150000 + admin Rp4000 -> menunggu transfer ke VA 8808-001
[E-Wallet]      Pesanan #INV-001 Rp150000 + admin Rp1500 -> push notifikasi ke 0812-2222
[Kartu Kredit]  Pesanan #INV-001 Rp150000 + admin Rp4500 -> otorisasi kartu **** 1234
[QRIS]          Pesanan #INV-001 Rp150000 + admin Rp1050 -> tampilkan kode QR
Error: metode tidak dikenal: gopay
```
`factorymethod.FactoryMethodDemo`
```
[Transfer Bank] Pesanan #INV-001 Rp150000 + admin Rp4000 -> menunggu transfer ke VA 8808-001
[E-Wallet]      Pesanan #INV-001 Rp150000 + admin Rp1500 -> push notifikasi ke 0812-2222
[Kartu Kredit]  Pesanan #INV-001 Rp150000 + admin Rp4500 -> otorisasi kartu **** 1234
[QRIS]          Pesanan #INV-001 Rp150000 + admin Rp1050 -> tampilkan kode QR
```

### 9.4 Urutan pembuatan class
| Langkah | File | Checkpoint |
| --- | --- | --- |
| 1 | Persiapan proyek | – |
| 2 | `model/Pelanggan` -> `model/Pesanan` | – |
| 3 | `product/PaymentGateway` (product dibuat pertama) | – |
| 4 | `TransferBankGateway` -> `EWalletGateway` -> `KartuKreditGateway` | – |
| 5 | `before/CheckoutServiceBefore` (3 metode) -> `BeforeDemo` | 3 metode jalan |
| 6 | **Simulasi kebutuhan baru:** `QrisGateway` + cabang qris di **3 method** | Output final; hitung 1 file baru + 3 method diedit |
| 7 | `simplefactory/GatewayFactory` -> `SimpleFactoryDemo` | 4 metode + error |
| 8 | `factorymethod/Checkout` | – |
| 9 | 3 concrete creator -> `FactoryMethodDemo` (tanpa QRIS dulu) | 3 baris |
| 10 | **Simulasi kebutuhan baru:** `QrisCheckout` + tambah ke array | 0 class lama diedit |
| 11 | `Main` | – |

---

## 10. Proyek 4 – `04-builder-reservasi-hotel` (Builder, domain hotel)

### 10.1 Aturan bisnis
| Field | Status | Default / Aturan |
| --- | --- | --- |
| `tamu : Tamu` | WAJIB | – |
| `tipeKamar : TipeKamar` | WAJIB | – |
| `checkIn : LocalDate` | WAJIB | tidak boleh sebelum hari ini |
| `jumlahMalam : int` | OPSIONAL | default 1, harus > 0 |
| `jumlahTamu : int` | OPSIONAL | default 1, maksimal kapasitas (+1 jika extra bed) |
| `sarapan : boolean` | OPSIONAL | default false, method `denganSarapan()` |
| `extraBed : boolean` | OPSIONAL | default false, method `denganExtraBed()` |
| `permintaanKhusus : String` | OPSIONAL | default `""` |
| `kodeVoucher : String` | OPSIONAL | default `null`; jika diisi harus diawali `HTL-` |

| `TipeKamar` | Harga/malam | Kapasitas |
| --- | --- | --- |
| `STANDARD` | 600000 | 2 |
| `DELUXE` | 900000 | 2 |
| `SUITE` | 1500000 | 4 |

Rumus: `total = jumlahMalam * (harga + (extraBed ? 100000 : 0) + (sarapan ? jumlahTamu * 50000 : 0))`.

### 10.2 Struktur `src/`
```
src/
├── Main.java
├── model/      Tamu, TipeKamar, Rupiah
├── before/     Reservasi, BeforeDemo
├── builder/    Reservasi, ReservasiBuilder, BuilderDemo
└── kuncijawaban/ latihan1..latihan4
```

### 10.3 Spesifikasi class
| Class | Spesifikasi |
| --- | --- |
| `model.Tamu` | Field `nama`, `telepon`; constructor biasa (2 field tidak perlu Builder, slide 34) + getter |
| `model.TipeKamar` | Enum dengan constructor `(long hargaPerMalam, int kapasitas)`, getter `getHargaPerMalam()`, `getKapasitas()` |
| `model.Rupiah` | `public static String format(long n) { return "Rp" + String.format(Locale.GERMANY, "%,d", n); }` -> `Rp2.300.000` (sudah diuji) |
| `before.Reservasi` | Constructor publik 9 argumen, urutan: `(Tamu tamu, TipeKamar tipeKamar, LocalDate checkIn, int jumlahMalam, int jumlahTamu, boolean sarapan, boolean extraBed, String permintaanKhusus, String kodeVoucher)`; menghitung total di constructor; tanpa validasi. `toString()` sama dengan versi Builder |
| `before.BeforeDemo` | Cetak `"Diinginkan: sarapan ya, extra bed tidak"`; cetak `new Reservasi(sinta, TipeKamar.DELUXE, LocalDate.now().plusDays(3), 2, 1, false, true, "", null)` (sengaja tertukar); cetak `"Ups: argumen sarapan dan extraBed tertukar, tetapi tetap compile."` |
| `builder.Reservasi` (produk) | Field `private final` untuk 9 field + `long total`. Tanpa setter. Constructor tidak public (package-private) dengan parameter lengkap, hanya dipanggil `ReservasiBuilder`. Getter: `getTamu`, `getTipeKamar`, `getCheckIn`, `getJumlahMalam`, `getJumlahTamu`, `isSarapan`, `isExtraBed`, `getPermintaanKhusus`, `getKodeVoucher`, `getTotal` |
| `toString()` | `"Reservasi " + tamu.getNama() + ": " + tipeKamar + ", " + jumlahMalam + " malam, " + jumlahTamu + " tamu, sarapan " + (sarapan ? "ya" : "tidak") + ", extra bed " + (extraBed ? "ya" : "tidak") + ", total " + Rupiah.format(total)` ditambah `", catatan: " + permintaanKhusus` **hanya jika** `permintaanKhusus` tidak kosong |
| `builder.ReservasiBuilder` (class terpisah, relasi `uses` ke `Reservasi`) | Constructor `ReservasiBuilder(Tamu tamu, TipeKamar tipeKamar, LocalDate checkIn)`. Method opsional yang mengembalikan `this` (tipe kembali `ReservasiBuilder`): `jumlahMalam(int)`, `jumlahTamu(int)`, `denganSarapan()`, `denganExtraBed()`, `permintaanKhusus(String)`, `kodeVoucher(String)` |
| `build()` | Validasi **berurutan**, masing-masing `throw new IllegalStateException(...)`: (1) `checkIn.isBefore(LocalDate.now())` -> `"tanggal check-in tidak boleh di masa lalu"`; (2) `jumlahMalam <= 0` -> `"jumlahMalam harus lebih dari 0"`; (3) `jumlahTamu > kapasitas + (extraBed ? 1 : 0)` -> `"jumlah tamu " + jumlahTamu + " melebihi kapasitas " + tipeKamar + " (" + kapasitas + (extraBed ? " + 1 extra bed" : "") + ")"`; (4) `kodeVoucher != null && !kodeVoucher.startsWith("HTL-")` -> `"kode voucher harus diawali HTL-"`. Lalu hitung total dan `return new Reservasi(tamu, tipeKamar, checkIn, jumlahMalam, jumlahTamu, sarapan, extraBed, permintaanKhusus, kodeVoucher, total);` |
| `builder.BuilderDemo` | (a) cetak reservasi valid (kode di bawah); (b) 3 percobaan dalam try/catch, masing-masing mencetak `"Ditolak: " + e.getMessage()`: `jumlahMalam(0)`; `jumlahTamu(4).denganExtraBed()` pada DELUXE; `kodeVoucher("DISKON10")`. Semua memakai `sinta`, `TipeKamar.DELUXE`, `LocalDate.now().plusDays(3)` |
| `Main` | `=== Before ===`, `=== Builder ===` |

Data contoh: `new Tamu("Sinta", "0813-3333")`.
```java
Reservasi r = new ReservasiBuilder(sinta, TipeKamar.DELUXE, LocalDate.now().plusDays(3))
        .jumlahMalam(2)
        .jumlahTamu(3)
        .denganExtraBed()
        .denganSarapan()
        .permintaanKhusus("Kamar lantai atas")
        .build();
```

### 10.4 Output
`before.BeforeDemo`
```
Diinginkan: sarapan ya, extra bed tidak
Reservasi Sinta: DELUXE, 2 malam, 1 tamu, sarapan tidak, extra bed ya, total Rp2.000.000
Ups: argumen sarapan dan extraBed tertukar, tetapi tetap compile.
```
`builder.BuilderDemo`
```
Reservasi Sinta: DELUXE, 2 malam, 3 tamu, sarapan ya, extra bed ya, total Rp2.300.000, catatan: Kamar lantai atas
Ditolak: jumlahMalam harus lebih dari 0
Ditolak: jumlah tamu 4 melebihi kapasitas DELUXE (2 + 1 extra bed)
Ditolak: kode voucher harus diawali HTL-
```
Cek hitungan: 2 × (900.000 + 100.000 + 3 × 50.000) = 2.300.000.

### 10.5 Urutan pembuatan class
| Langkah | File | Checkpoint |
| --- | --- | --- |
| 1 | Persiapan proyek | – |
| 2 | `model/Tamu` -> `model/TipeKamar` -> `model/Rupiah` | – |
| 3 | `before/Reservasi` -> `before/BeforeDemo` | Tertukar tapi compile |
| 4 | `builder/Reservasi` (produk): field final, constructor tidak public, getter, `toString` | – |
| 5 | `builder/ReservasiBuilder`: field wajib + constructor, field opsional + default | – |
| 6 | `ReservasiBuilder`: 6 method opsional `return this` | – |
| 7 | `ReservasiBuilder.build()`: 4 validasi berurutan + hitung total | – |
| 8 | `builder/BuilderDemo` | 1 valid + 3 ditolak |
| 9 | `Main` | – |

---

## 11. Proyek 5 – `05-singleton-logger-aplikasi` (Singleton, domain aplikasi)

**Kasus:** Beberapa modul aplikasi (auth, order) menulis log. Jika setiap modul membuat `Logger` sendiri, riwayat log terpecah dan tidak ada satu tempat yang tahu semua kejadian yang sudah berlangsung. Singleton menjamin **satu** `Logger` untuk seluruh aplikasi.

| Elemen Singleton | Class |
| --- | --- |
| Singleton | `after.Logger` |
| Client | `after.AuthService`, `after.OrderService` |

### 11.1 Struktur `src/`
```
src/
├── Main.java
├── before/        Logger, AuthService, OrderService, BeforeDemo
├── after/         Logger, AuthService, OrderService, AfterDemo
├── threadsafety/  SyncLogger, ConcurrencyDemo
└── enumversion/   EnumLogger, EnumDemo
```

### 11.2 Spesifikasi class
| Class | Spesifikasi |
| --- | --- |
| `before.Logger` | Constructor public. Field `private List<String> baris = new ArrayList<>();`. `tambah(String isi)` menambah lalu mencetak `"[LOG] " + isi`. `cetakSemua()` mencetak `"Total baris log: " + baris.size()` |
| `before.AuthService` | Field `private final Logger logger = new Logger();`. `login(String user)` memanggil `logger.tambah("auth: user " + user + " login")` |
| `before.OrderService` | Field sama. `buatPesanan(String id)` memanggil `logger.tambah("order: pesanan " + id + " dibuat")` |
| `before.BeforeDemo` | `new AuthService().login("budi");` lalu `new OrderService().buatPesanan("INV-001");` lalu `new Logger().cetakSemua();` |
| `after.Logger` | Empat langkah Singleton seperti Proyek 1: `// (1)` constructor private, `// (2)` satu field static, `// (3)` satu pintu akses, `// (4)` dibuat saat pertama dipakai. Isi `tambah` dan `cetakSemua` sama dengan before |
| `after.AuthService`, `after.OrderService` | Sama dengan before, tetapi field `= Logger.getInstance();` |
| `after.AfterDemo` | Panggilan yang sama dengan BeforeDemo, tetapi diakhiri `Logger.getInstance().cetakSemua();` lalu cetak `"Same object? " + (Logger.getInstance() == Logger.getInstance())` |
| `threadsafety.SyncLogger` | Singleton dengan Holder. `tambah` dan `cetakSemua` **`synchronized`**; `tambah` hanya menambah (tidak mencetak) agar 100 baris tidak membanjiri output |
| `threadsafety.ConcurrencyDemo` | 5 thread x 20 `tambah` (pola `CountDownLatch` + `join` seperti Proyek 2), lalu cetak `"5 komponen x 20 baris log = 100 baris"` dan panggil `SyncLogger.getInstance().cetakSemua()` |
| `enumversion.EnumLogger` | `public enum EnumLogger { INSTANCE; ... }` dengan field `baris`, `tambah` (mencetak), dan `cetakSemua` |
| `enumversion.EnumDemo` | `EnumLogger.INSTANCE.tambah("enum: layanan mulai");` lalu `EnumLogger.INSTANCE.cetakSemua();` |
| `Main` | Judul + demo: `=== Before ===`, `=== After (Singleton) ===`, `=== Thread Safety ===`, `=== Enum ===` (format sama dengan Proyek 1) |

### 11.3 Output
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

### 11.4 Urutan pembuatan class
| Langkah | File | Checkpoint |
| --- | --- | --- |
| 1 | Persiapan proyek | – |
| 2 | `before/Logger` -> `AuthService` -> `OrderService` -> `BeforeDemo` | Riwayat log terpecah: `Total baris log: 0` |
| 3 | `after/Logger` (4 langkah) | `new Logger()` di luar class tidak bisa compile |
| 4 | `after/AuthService` -> `OrderService` -> `AfterDemo` | Total 2, `Same object? true` |
| 5 | `threadsafety/SyncLogger` -> `ConcurrencyDemo` | Total 100 walau diakses 5 thread |
| 6 | `enumversion/EnumLogger` -> `EnumDemo` | Total 1 |
| 7 | `Main` | Semua demo tampil |

File expected: `before.BeforeDemo.txt`, `after.AfterDemo.txt`, `threadsafety.ConcurrencyDemo.txt`, `enumversion.EnumDemo.txt` di `tools/expected/05-singleton-logger-aplikasi/`.
README: 15 bagian sesuai 15.3; bagian Latihan diisi keterangan bahwa proyek ini **belum punya latihan** (latihan Singleton ada di proyek 01 dan 02); tambahan khusus tabel `## Log Terpecah vs Terpusat`.

---

## 12. Proyek 6 – `06-factorymethod-ekspedisi-kurir` (Factory Method, domain ekspedisi)

**Kasus:** Kirim paket lewat JNE, J&T, atau SiCepat; belakangan ditambah AnterAja. Pertanyaan pattern: siapa yang memilih kurir yang dibuat?

| Elemen | Class |
| --- | --- |
| Product | `product.Kurir` |
| Concrete Product | `JneKurir`, `JntKurir`, `SicepatKurir`, `AnterajaKurir` |
| Creator | `factorymethod.Pengiriman` |
| Concrete Creator | `JnePengiriman`, `JntPengiriman`, `SicepatPengiriman`, `AnterajaPengiriman` |

### 12.1 Struktur `src/`
```
src/
├── Main.java
├── model/          Paket
├── product/        Kurir, JneKurir, JntKurir, SicepatKurir, AnterajaKurir
├── before/         KirimServiceBefore, BeforeDemo
├── simplefactory/  KurirFactory, SimpleFactoryDemo
└── factorymethod/  Pengiriman, JnePengiriman, JntPengiriman, SicepatPengiriman, AnterajaPengiriman, FactoryMethodDemo
```

### 12.2 Spesifikasi class
| Class | Spesifikasi |
| --- | --- |
| `model.Paket` | Field `String id`, `String alamat`. Constructor + getter |
| `product.Kurir` | `public interface Kurir { void kirim(Paket paket); void lacak(Paket paket); }` |
| `JneKurir` | kirim mencetak `"[JNE] kirim " + paket.getId() + " ke " + paket.getAlamat()`; lacak mencetak `"[JNE] lacak " + paket.getId() + ": dalam perjalanan"` |
| `JntKurir` | Sama dengan label `J&T` |
| `SicepatKurir` | Sama dengan label `SiCepat` |
| `AnterajaKurir` | Sama dengan label `AnterAja` |
| `before.KirimServiceBefore` | Dua method (`kirim`, `lacak`) dengan if/else **sama** (disalin) untuk kode `"jne"`, `"jnt"`, `"sicepat"`, `"anteraja"` yang membuat `new XxxKurir()`. Kode tidak dikenal: tidak mencetak apa pun |
| `before.BeforeDemo` | `kirim(p, "jne"); kirim(p, "sicepat"); lacak(p, "jnt");` |
| `simplefactory.KurirFactory` | `public static Kurir create(String kode)` dengan `switch` klasik 4 kode; `default: throw new IllegalArgumentException("kurir tidak dikenal: " + kode);` |
| `simplefactory.SimpleFactoryDemo` | `create("jne").kirim(p); create("sicepat").kirim(p);` lalu try `create("tiki")` dan catch -> `"Error: " + e.getMessage()` |
| `factorymethod.Pengiriman` | `public abstract class Pengiriman { protected abstract Kurir create(); public void kirimPaket(Paket p) { create().kirim(p); } }` |
| `JnePengiriman` dst. | `extends Pengiriman`, `create()` mengembalikan kurir pasangannya |
| `factorymethod.FactoryMethodDemo` | `Pengiriman[] daftar = { new JnePengiriman(), new JntPengiriman(), new SicepatPengiriman(), new AnterajaPengiriman() };` loop `kirimPaket(p)` |
| `Main` | `=== Before ===`, `=== Simple Factory ===`, `=== Factory Method ===` (format sama dengan Proyek 1) |

Data contoh: `new Paket("INV-101", "Jalan Merdeka 1")`.

### 12.3 Output
`before.BeforeDemo`
```
[JNE] kirim INV-101 ke Jalan Merdeka 1
[SiCepat] kirim INV-101 ke Jalan Merdeka 1
[J&T] lacak INV-101: dalam perjalanan
```
`simplefactory.SimpleFactoryDemo`
```
[JNE] kirim INV-101 ke Jalan Merdeka 1
[SiCepat] kirim INV-101 ke Jalan Merdeka 1
Error: kurir tidak dikenal: tiki
```
`factorymethod.FactoryMethodDemo`
```
[JNE] kirim INV-101 ke Jalan Merdeka 1
[J&T] kirim INV-101 ke Jalan Merdeka 1
[SiCepat] kirim INV-101 ke Jalan Merdeka 1
[AnterAja] kirim INV-101 ke Jalan Merdeka 1
```

### 12.4 Urutan pembuatan class
| Langkah | File | Checkpoint |
| --- | --- | --- |
| 1 | Persiapan proyek | – |
| 2 | `model/Paket` | – |
| 3 | `product/Kurir` (product dibuat pertama) | – |
| 4 | `JneKurir` -> `JntKurir` -> `SicepatKurir` | – |
| 5 | `before/KirimServiceBefore` (2 method x 3 kode) -> `BeforeDemo` | 3 baris jalan |
| 6 | **Simulasi kebutuhan baru:** `AnterajaKurir` + cabang anteraja di **2 method** | Output final; 1 file baru, 2 method diedit |
| 7 | `simplefactory/KurirFactory` -> `SimpleFactoryDemo` | 4 kode + error |
| 8 | `factorymethod/Pengiriman` | – |
| 9 | 3 concrete creator -> `FactoryMethodDemo` (tanpa AnterAja dulu) | 3 baris |
| 10 | **Simulasi kebutuhan baru:** `AnterajaPengiriman` + tambah ke array | 0 class lama diedit |
| 11 | `Main` | Semua demo tampil |

Catatan: file akhir adalah versi lengkap (4 kurir). Langkah 5/9 di README menjelaskan versi sementara dalam teks, lalu 6/10 menunjukkan potongan yang ditambahkan.
File expected: `before.BeforeDemo.txt`, `simplefactory.SimpleFactoryDemo.txt`, `factorymethod.FactoryMethodDemo.txt` di `tools/expected/06-factorymethod-ekspedisi-kurir/`.
README: 15 bagian sesuai 15.3; bagian Latihan diisi keterangan bahwa proyek ini **belum punya latihan** (latihan Factory Method ada di proyek 01 dan 03); tambahan khusus tabel `## Tambah AnterAja: Before vs Simple Factory vs Factory Method`.

---

## 13. Proyek 7 – `07-builder-pizza-pesanan` (Builder, domain restoran)

**Kasus:** Pesanan pizza kustom: ukuran wajib, banyak pilihan opsional (roti, topping, extra keju, catatan, kode promo) plus validasi sebelum pesanan jadi.

### 13.1 Aturan bisnis
| Field | Status | Default / Aturan |
| --- | --- | --- |
| `pemesan : String` | WAJIB | tidak boleh kosong |
| `ukuran : UkuranPizza` | WAJIB | – |
| `rotiTepi : String` | OPSIONAL | default `"reguler"` |
| `jumlahTopping : int` | OPSIONAL | default 0, tidak boleh negatif, maksimal 4 |
| `extraKeju : boolean` | OPSIONAL | default false, method `denganExtraKeju()` |
| `catatan : String` | OPSIONAL | default `""` |
| `kodePromo : String` | OPSIONAL | default `null`; jika diisi harus diawali `PIZZA-` |

| `UkuranPizza` | Harga |
| --- | --- |
| `KECIL` | 50000 |
| `SEDANG` | 80000 |
| `BESAR` | 120000 |

Rumus: `total = harga(ukuran) + jumlahTopping * 12000 + (extraKeju ? 10000 : 0)`.

### 13.2 Struktur `src/`
```
src/
├── Main.java
├── model/      UkuranPizza, Rupiah
├── before/     Pizza, BeforeDemo
└── builder/    Pizza, PizzaBuilder, BuilderDemo
```

### 13.3 Spesifikasi class
| Class | Spesifikasi |
| --- | --- |
| `model.UkuranPizza` | Enum dengan constructor `(long harga)`, getter `getHarga()` |
| `model.Rupiah` | `public static String format(long n) { return "Rp" + String.format(Locale.GERMANY, "%,d", n); }` (sama dengan Proyek 4) |
| `before.Pizza` | Constructor publik 7 argumen, urutan: `(String pemesan, UkuranPizza ukuran, String rotiTepi, int jumlahTopping, boolean extraKeju, String catatan, String kodePromo)`; menghitung total di constructor; tanpa validasi. `toString()` sama dengan versi Builder |
| `before.BeforeDemo` | Cetak `"Diinginkan: extra keju ya, topping tidak"`; buat `new Pizza("Rina", UkuranPizza.BESAR, "reguler", 1, false, "", null)` (sengaja tertukar) dan cetak; cetak `"Oops: argumen topping dan extraKeju tertukar, tetapi tetap compile."` |
| `builder.Pizza` (produk) | Field `private final` untuk 7 field + `long total`. Tanpa setter. Constructor tidak public (package-private) dengan parameter lengkap, hanya dipanggil `PizzaBuilder`. Getter semua field. `toString()` = `"Pizza " + pemesan + ": " + ukuran + ", roti " + rotiTepi + ", " + jumlahTopping + " topping, extra keju " + (extraKeju ? "ya" : "tidak") + ", total " + Rupiah.format(total)` ditambah `", catatan: " + catatan` **hanya jika** catatan tidak kosong |
| `builder.PizzaBuilder` (class terpisah, relasi `uses` ke `Pizza`) | Constructor `PizzaBuilder(String pemesan, UkuranPizza ukuran)`. Method opsional `return this` (tipe kembali `PizzaBuilder`): `rotiTepi(String)`, `jumlahTopping(int)`, `denganExtraKeju()`, `catatan(String)`, `kodePromo(String)` |
| `build()` | Validasi **berurutan**: (1) `pemesan == null || pemesan.isEmpty()` -> `"nama pemesan tidak boleh kosong"`; (2) `jumlahTopping < 0` -> `"jumlahTopping tidak boleh negatif"`; (3) `jumlahTopping > 4` -> `"jumlahTopping maksimal 4"`; (4) `kodePromo != null && !kodePromo.startsWith("PIZZA-")` -> `"kode promo harus diawali PIZZA-"`. Lalu hitung total dan `return new Pizza(pemesan, ukuran, rotiTepi, jumlahTopping, extraKeju, catatan, kodePromo, total);` |
| `builder.BuilderDemo` | (a) cetak pesanan valid (kode di bawah); (b) 3 percobaan dalam try/catch, masing-masing mencetak `"Ditolak: " + e.getMessage()`: `"", BESAR` (nama kosong); `.jumlahTopping(5)`; `.kodePromo("HEMAT")`. Semua memakai `"Rina"` dan `BESAR` |
| `Main` | `=== Before ===`, `=== Builder ===` |

```java
Pizza p = new PizzaBuilder("Rina", UkuranPizza.BESAR)
        .rotiTepi("tipis")
        .jumlahTopping(3)
        .denganExtraKeju()
        .catatan("Tanpa bawang")
        .build();
```

### 13.4 Output
`before.BeforeDemo`
```
Diinginkan: extra keju ya, topping tidak
Pizza Rina: BESAR, roti reguler, 1 topping, extra keju tidak, total Rp132000
Oops: argumen topping dan extraKeju tertukar, tetapi tetap compile.
```
`builder.BuilderDemo`
```
Pizza Rina: BESAR, roti tipis, 3 topping, extra keju ya, total Rp166000, catatan: Tanpa bawang
Ditolak: nama pemesan tidak boleh kosong
Ditolak: jumlahTopping maksimal 4
Ditolak: kode promo harus diawali PIZZA-
```
Cek hitungan: 120000 + 3 x 12000 + 10000 = 166000.

### 13.5 Urutan pembuatan class
| Langkah | File | Checkpoint |
| --- | --- | --- |
| 1 | Persiapan proyek | – |
| 2 | `model/UkuranPizza` -> `model/Rupiah` | – |
| 3 | `before/Pizza` -> `before/BeforeDemo` | Tertukar tapi compile |
| 4 | `builder/Pizza` (produk): field final, constructor tidak public, getter, `toString` | – |
| 5 | `builder/PizzaBuilder`: field wajib + constructor, field opsional + default | – |
| 6 | `PizzaBuilder`: 5 method opsional `return this` | – |
| 7 | `PizzaBuilder.build()`: 4 validasi berurutan + hitung total | – |
| 8 | `builder/BuilderDemo` | 1 valid + 3 ditolak |
| 9 | `Main` | Semua demo tampil |

File expected: `before.BeforeDemo.txt`, `builder.BuilderDemo.txt` di `tools/expected/07-builder-pizza-pesanan/`.
README: 15 bagian sesuai 15.3; bagian Latihan diisi keterangan bahwa proyek ini **belum punya latihan** (latihan Builder ada di proyek 01 dan 04); tambahan khusus tabel `## Sebelum vs Sesudah untuk Setiap Pilihan` (padanan slide 32).

---

## 14. Latihan & Kunci Jawaban

### 14.1 Aturan umum
| Item | Ketentuan |
| --- | --- |
| Soal | `<proyek>/LATIHAN.md` |
| Kunci | `<proyek>/KUNCI_JAWABAN.md` |
| Kode solusi | `src/kuncijawaban/latihanN/`, package `kuncijawaban.latihanN`, demo bernama `LatihanNDemo`. Jika latihan mengubah class yang sudah ada, class itu **disalin** ke package latihan dan diubah di sana; kode materi tidak boleh diubah |
| Tempat mahasiswa bekerja | Package `latihan.latihanN` yang dibuat sendiri oleh mahasiswa |
| Expected output | Setiap `LatihanNDemo` punya file di `tools/expected/<proyek>/` |
| Latihan tanpa kode | Ditandai "(tertulis)"; jawabannya hanya ada di `KUNCI_JAWABAN.md` |

### 14.2 Proyek 1 (5 latihan)
| No | Latihan | Tingkat | Jenis | Package kunci |
| --- | --- | --- | --- | --- |
| 1 | Singleton - setting baru | ⭐ | Kode | `kuncijawaban.latihan1` |
| 2 | Singleton - double-checked locking | ⭐⭐ | Kode | `kuncijawaban.latihan2` |
| 3 | Factory Method - kanal SMS | ⭐ | Kode | `kuncijawaban.latihan3` |
| 4 | Builder - batas perpanjangan | ⭐⭐ | Kode | `kuncijawaban.latihan4` |
| 5 | Kenali strukturnya | ⭐⭐ | Tertulis | (tanpa kode) |

### 14.3 Proyek 2 (4 latihan)
| No | Latihan | Tingkat | Jenis | Package kunci |
| --- | --- | --- | --- | --- |
| 1 | Reset harian | ⭐ | Kode | `kuncijawaban.latihan1` |
| 2 | Banyak poli | ⭐⭐ | Kode | `kuncijawaban.latihan2` |
| 3 | Eksperimen thread safety | ⭐⭐ | Kode | `kuncijawaban.latihan3` |
| 4 | Singleton yang bisa diuji | ⭐⭐⭐ | Kode | `kuncijawaban.latihan4` |

### 14.4 Proyek 3 (4 latihan)
| No | Latihan | Tingkat | Jenis | Package kunci |
| --- | --- | --- | --- | --- |
| 1 | PayLater | ⭐ | Kode | `kuncijawaban.latihan1` |
| 2 | Aturan bersama | ⭐⭐ | Kode | `kuncijawaban.latihan2` |
| 3 | Hitung biaya perubahan | ⭐⭐ | Tertulis | (tanpa kode) |
| 4 | Memilih creator saat runtime | ⭐⭐⭐ | Kode | `kuncijawaban.latihan4` |

### 14.5 Proyek 4 (4 latihan)
| No | Latihan | Tingkat | Jenis | Package kunci |
| --- | --- | --- | --- | --- |
| 1 | Late checkout | ⭐ | Kode | `kuncijawaban.latihan1` |
| 2 | Aturan baru (SUITE minimal 2 malam) | ⭐ | Kode | `kuncijawaban.latihan2` |
| 3 | Ubah reservasi tanpa setter | ⭐⭐ | Kode | `kuncijawaban.latihan3` |
| 4 | Paket siap pakai | ⭐⭐⭐ | Kode | `kuncijawaban.latihan4` |

> Detail setiap latihan (soal, ringkasan solusi, kode inti, output yang diharapkan) ada di
> `tools/spec-latihan-rinci.md` (lokal, tidak di-push) dan di `KUNCI_JAWABAN.md` masing-masing proyek.
> File expected untuk demo latihan menyalin blok "Output" dari `tools/spec-latihan-rinci.md`.

### 14.6 Format `LATIHAN.md`
```markdown
# Latihan – <nama proyek>
> Kerjakan dulu sebelum membuka KUNCI_JAWABAN.md.
> Tempat mengerjakan: buat package `latihan.latihanN` di `src/`.

## Latihan N – <judul> (<⭐...>)
**Pattern:** ...
**Tujuan:** <1 kalimat>
**Soal:** ...
**Batasan:** ... (mis. "tidak boleh mengedit class lama")
**Petunjuk:** <1–2 poin>
**Output yang diharapkan:**
```
(tutup dengan blok kode berisi output dari `tools/spec-latihan-rinci.md`)

### 14.7 Format `KUNCI_JAWABAN.md`
Untuk setiap latihan, dengan urutan: `## Latihan N – <judul>`, **Ringkasan solusi** (2–3 kalimat), **File dibuat / diubah** (tabel), **Kode inti** (disalin dari `src/kuncijawaban/latihanN/`, bagian yang relevan saja), **Output** (hasil asli), **Kaitan dengan materi** (sebut slide), **Kesalahan umum** (1–3 poin).

---

## 15. Spesifikasi README

### 15.1 README induk (`/README.md`), urutan bagian
1. `# Creational Design Patterns – CCDP Minggu 10` + 1 paragraf deskripsi.
2. `## Tujuan Belajar`: setelah Minggu 10 mahasiswa mampu (1) menjelaskan kenapa pembuatan objek adalah bagian yang paling sering berubah, (2) mengenali masalah yang dijawab Singleton, Factory Method, dan Builder, (3) membuat ketiganya di Java, (4) memeriksa implementasi dengan checklist, (5) menilai kapan pattern berlebihan.
3. `## Prasyarat`: class & object, `static`, interface, abstract class & inheritance, nested class, exception, dasar thread.
4. `## Kebutuhan`: JDK 25 (Temurin) dan IntelliJ IDEA; cara mengunduh JDK: `File > Project Structure > SDKs > + > Download JDK`.
5. `## Daftar Proyek`: tabel kolom No, Folder (link), Pattern, Domain, Latihan (link `LATIHAN.md`; untuk proyek 05–07 diisi `-` karena belum ada).
6. `## Alur Belajar Minggu 10`: tabel 15.2 + diagram Mermaid 15.5.
7. `## Cara Clone & Membuka`: `git clone https://github.com/<username>/minggu10-ccdp.git`, lalu `File > Open` dan pilih **folder proyek** (mis. `01-ccdp-week10-creational`), bukan folder root. Jika muncul "Project JDK is not defined", klik *Setup SDK* dan pilih JDK 25.
8. `## Cara Memakai Latihan`: kerjakan di `latihan.latihanN`, buka `KUNCI_JAWABAN.md` setelah mencoba, bandingkan dengan `src/kuncijawaban/`.
9. `## Pattern Mana yang Dipakai Kapan?`: tabel 3 kolom (Singleton, Factory Method, Builder) × baris Pertanyaan / Gunakan saat / Waspadai, isi dari slide 42.
10. `## Struktur Repository`: tree tanpa `tools/` dan file materi (`PLAN.md` ikut ditampilkan).
11. `## Kredit`: materi oleh Adam Mukharil Bachtiar.

### 15.2 Tabel Alur Belajar Minggu 10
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

Di bawah tabel: *"Tahap 2–4, 5–7, dan 8–10 boleh dikerjakan di hari yang berbeda."*

*Proyek 05–07 adalah contoh tambahan per pattern tanpa latihan: baca 05 setelah tahap 2 (Singleton), 06 setelah tahap 6 (Factory Method), dan 07 setelah tahap 9 (Builder).*

### 15.3 README per proyek, urutan bagian (semua wajib)
| No | Judul bagian | Isi |
| --- | --- | --- |
| 1 | `# <Pattern> – <Domain>` | 1 kalimat definisi pattern |
| 2 | `## Posisi di Alur Belajar` | "Tahap X–Y pada Alur Belajar Minggu 10" + link `../README.md` |
| 3 | `## Masalah (Before)` | Potongan kode before + output before |
| 4 | `## Solusi (After)` | Potongan kode inti dengan penanda `// (1)...` |
| 5 | `## Diagram Class` | Mermaid `classDiagram` lengkap sesuai aturan 15.5: semua class materi (termasuk package `model`), anggota sesuai source, relasi sesuai kode |
| 6 | `## Diagram Alur` | Mermaid `flowchart` atau `sequenceDiagram` |
| 7 | `## Pemetaan Komponen` | Tabel peran pattern -> class |
| 8 | `## Struktur Folder` | Tree `src/` |
| 9 | `## Urutan Pembuatan Class (Buat Ulang dari Nol)` | Format 15.4, isi dari tabel urutan di bagian 7.3 / 8.4 / 9.4 / 10.5 / 11.4 / 12.4 / 13.4 |
| 10 | `## Cara Menjalankan` | IntelliJ (klik kanan class demo > Run) + terminal (`javac -d out $(find src -name "*.java")` lalu `java -cp out <class>`) |
| 11 | `## Contoh Output` | Output asli semua demo |
| 12 | `## Checklist Pattern` | Checklist slide 38/39/40, setiap butir ✓ + nama class/method |
| 13 | `## Kelebihan & Biaya` | Dari slide 15 / 26 / 34 |
| 14 | `## Kapan Tidak Dipakai` | Dari bagian "Cost" dan "Watch out" slide 15, 26, 34, 42 |
| 15 | `## Latihan` | Tabel judul + tingkat, link `LATIHAN.md` dan `KUNCI_JAWABAN.md`; untuk proyek 05–07 diisi keterangan "belum ada latihan di proyek ini" |

Tambahan khusus: Proyek 1 punya tabel `## Slide -> File` setelah bagian 8 dan sub-bagian perbandingan 4 varian thread safety. Proyek 2 punya `## Singleton vs Dependency Injection`. Proyek 3 punya tabel "Tambah QRIS: Before vs Simple Factory vs Factory Method". Proyek 4 punya tabel "Sebelum vs sesudah untuk setiap argumen" (padanan slide 32). Proyek 5 punya tabel `## Log Terpecah vs Terpusat`. Proyek 6 punya tabel `## Tambah AnterAja: Before vs Simple Factory vs Factory Method`. Proyek 7 punya tabel `## Sebelum vs Sesudah untuk Setiap Pilihan` (padanan slide 32).

### 15.4 Format "Urutan Pembuatan Class"
Diawali sub-bagian `### Persiapan` (langkah IntelliJ: `File > New > Project...` -> Java -> Build system IntelliJ -> JDK 25 -> Location -> hapus centang *Add sample code* -> buat package), lalu setiap langkah:
````markdown
### Langkah B4 – Ubah LibraryConfig menjadi Singleton
**File:** `src/singleton/after/LibraryConfig.java`
**Kenapa sekarang:** client di langkah B5 membutuhkan `getInstance()`.
**Tulis:**
1. Constructor `private`
2. Field `private static LibraryConfig instance`
3. Method `public static LibraryConfig getInstance()`
4. `if (instance == null) instance = new LibraryConfig();`

```java
<kode lengkap file, disalin dari src>
```

**Cek:** coba tulis `new LibraryConfig()` di class lain -> harus compile error.
````
Aturan: setiap langkah punya File, Kenapa sekarang, Tulis, kode lengkap, dan Cek. Setiap akhir kelompok (A, B, C, ...) ada `**Checkpoint:**` berisi class yang di-Run dan output yang diharapkan. Langkah simulasi kebutuhan baru diberi judul diawali `[Kebutuhan baru]` dan diakhiri pertanyaan *"Berapa file lama yang kamu edit?"* beserta jawabannya.

### 15.5 Aturan Mermaid (agar pasti ter-render di GitHub)
- Pakai hanya `classDiagram`, `flowchart LR`/`TD`, atau `sequenceDiagram`.
- Stereotype ditulis `<<interface>>`, `<<abstract>>`, `<<enum>>` di dalam blok class.
- Jangan memakai karakter `«»`, tanda kutip di nama class, atau generic `<T>`; ganti `Map<String, X>` dengan `Map~String, X~`.
- Label panah pendek tanpa tanda baca khusus, mis. `Reminder ..> Sender : creates`.
- **Diagram class wajib memuat SEMUA class materi pada kode `src`**, terutama class di package `model` (mis. `Anggota`, `Buku`, `Pasien`, `Pelanggan`, `Pesanan`, `Tamu`, `TipeKamar`, `Rupiah`, `Paket`, `UkuranPizza`). Class demo (`*Demo`) dan `Main` tidak wajib digambar.
- Anggota class (field dan method) ditulis sesuai source: nama dan tipe sama persis, dan jangan menampilkan anggota yang tidak ada di kode.
- Relasi mengikuti pemakaian nyata di kode: `..>` untuk uses/membuat, `..|>` untuk `implements`, `--|>` untuk `extends`, `-->` untuk menyimpan referensi (field).
- Static ditandai `$`, mis. `-instance$ LibraryConfig` dan `+getInstance()$ LibraryConfig`.
- Class bernama sama di package berbeda (mis. `before` vs `after`/`builder`) digambar pada **blok diagram terpisah** yang diberi subjudul, karena satu blok tidak boleh memuat dua class dengan nama sama.
- Contoh alur belajar:
```mermaid
flowchart LR
    T0[0 Persiapan] --> T1[1 Masalah]
    T1 --> T2[2-4 Singleton]
    T2 --> T5[5-7 Factory Method]
    T5 --> T8[8-10 Builder]
    T8 --> T11[11 Rangkuman]
```

### 15.6 Aturan penulisan semua dokumen
- Bahasa Indonesia; nama class dan kode sama dengan source.
- Output yang ditulis adalah hasil menjalankan program yang sebenarnya.
- Potongan kode disalin dari source final.
- Tidak menyinggung isi slide 44–48.

---

## 16. Push ke GitHub

### 16.1 Persiapan (STOP 1)
User menjalankan sendiri:
```bash
gh auth login          # GitHub.com > HTTPS > Login with a web browser
git config --global user.name "<Nama>"
git config --global user.email "<email-github>"
```
AI pelaksana memastikan dengan `gh auth status` (harus "Logged in") dan `git config --global user.name` (tidak kosong).

### 16.2 Commit bertahap
```bash
cd /Users/adammb/Documents/java-project/minggu10-ccdp
git init -b main
git add .gitignore
git status --short     # tools/ dan 10_Creational_...md TIDAK boleh muncul
git commit -m "chore: add gitignore"
git add PLAN.md
git status --short     # hanya PLAN.md yang boleh ter-stage
git commit -m "docs: add execution plan"
git add README.md
git commit -m "docs: add root README with week 10 learning path"
git add 01-ccdp-week10-creational
git commit -m "feat(library): singleton, factory method, and builder examples with exercises"
git add 02-singleton-antrean-klinik
git commit -m "feat(singleton): clinic queue number example with exercises"
git add 03-factorymethod-pembayaran
git commit -m "feat(factory-method): online store payment example with exercises"
git add 04-builder-reservasi-hotel
git commit -m "feat(builder): hotel reservation example with exercises"
git add 05-singleton-logger-aplikasi
git commit -m "feat(singleton): logger example project"
git add 06-factorymethod-ekspedisi-kurir
git commit -m "feat(factory-method): courier expedition example project"
git add 07-builder-pizza-pesanan
git commit -m "feat(builder): pizza order example project"
```

### 16.3 Pemeriksaan sebelum push (STOP 2)
```bash
git log --oneline                                   # 10 commit
git ls-files | grep -E "10_Creational|tools/|\.class$|/out/|workspace.xml|\.DS_Store"   # harus KOSONG
git ls-files | grep -c "^PLAN.md$"                  # harus 1
git status --short                                  # harus kosong
```
Tampilkan hasilnya ke user dan minta persetujuan.

### 16.4 Push (setelah disetujui)
```bash
gh repo create minggu10-ccdp --public --source=. --remote=origin \
  --description "Contoh Creational Design Patterns (Singleton, Factory Method, Builder) dalam Java" --push
gh repo edit --add-topic java,design-patterns,singleton,factory-method,builder,intellij-idea
```
Jika `gh repo create` gagal karena nama sudah dipakai: **BERHENTI** dan tanya user.

### 16.5 Verifikasi setelah push
```bash
gh repo view --web                                  # opsional, buka di browser
rm -rf /private/var/folders/mm/rmzfdrds49vd28lhf66jynt80000gn/T/opencode/clone-test
git clone "$(gh repo view --json url -q .url)" /private/var/folders/mm/rmzfdrds49vd28lhf66jynt80000gn/T/opencode/clone-test
ls /private/var/folders/mm/rmzfdrds49vd28lhf66jynt80000gn/T/opencode/clone-test       # ada PLAN.md; tidak ada tools/ dan file materi
```
Lalu salin `tools/` ke folder clone tersebut dan jalankan `tools/verify.sh`: harus `SEMUA LULUS`. Ini membuktikan hasil clone bisa dikompilasi.

### 16.6 Alur perubahan berikutnya (ditulis juga di README induk bagian akhir)
`git add` -> `git commit -m "fix: ..."` -> `git push`. Untuk perubahan besar: `git switch -c feature/<nama>`, lalu Pull Request.

---

## 17. Daftar Tugas Eksekusi

Kerjakan berurutan. "Cek" wajib lulus sebelum lanjut.

| ID | Tugas | Cek |
| --- | --- | --- |
| T01 | Buat `.gitignore` (5.3) | File ada, isinya sama dengan 5.3 |
| T02 | Buat `tools/verify.sh` (6.2), `chmod +x` | `bash -n tools/verify.sh` tanpa error |
| T03 | Buat 4 folder proyek + file IntelliJ (5.2) masing-masing | 3 file IntelliJ ada di setiap proyek |
| T04 | Proyek 1: `model` + `singleton.before` + expected-nya | `tools/verify.sh 01-ccdp-week10-creational` LULUS (`Main` dibuat di T09; selama belum ada, verify melewatinya) |
| T05 | Proyek 1: `singleton.after`, `cookies`, `threadsafety` + expected | verify LULUS |
| T06 | Proyek 1: `factorymethod` (product, before, simplefactory, creator) + expected | verify LULUS |
| T07 | Proyek 1: `builder.before`, `builder` + expected | verify LULUS |
| T08 | Proyek 1: kunci jawaban latihan 1–4 + expected | verify LULUS |
| T09 | Proyek 1: `Main` lengkap | verify LULUS; `Main` berjalan |
| T10 | Proyek 2: semua class materi + `Main` + expected (bagian 8) | `tools/verify.sh 02-singleton-antrean-klinik` LULUS |
| T11 | Proyek 2: kunci jawaban latihan 1–4 + expected | verify LULUS |
| T12 | Proyek 3: semua class materi + `Main` + expected (bagian 9) | `tools/verify.sh 03-factorymethod-pembayaran` LULUS |
| T13 | Proyek 3: kunci jawaban latihan 1, 2, 4 + expected | verify LULUS |
| T14 | Proyek 4: semua class materi + `Main` + expected (bagian 10) | `tools/verify.sh 04-builder-reservasi-hotel` LULUS |
| T15 | Proyek 4: kunci jawaban latihan 1–4 + expected | verify LULUS |
| T16 | Jalankan `tools/verify.sh` (semua proyek) | `SEMUA LULUS` |
| T17 | Cek larangan sintaks dengan 2 perintah di bawah tabel ini | Keduanya tidak mencetak apa pun |
| T20 | `LATIHAN.md` + `KUNCI_JAWABAN.md` Proyek 1 (14.6, 14.7) | Ada 5 latihan; output di dokumen sama dengan file expected |
| T21 | Idem Proyek 2 | 4 latihan |
| T22 | Idem Proyek 3 | 4 latihan |
| T23 | Idem Proyek 4 | 4 latihan |
| T30 | README Proyek 1 (15.3, 15.4) | 15 bagian + tabel Slide -> File; semua kode di README sama dengan source |
| T31 | README Proyek 2 | 15 bagian + bagian DI |
| T32 | README Proyek 3 | 15 bagian + tabel QRIS |
| T33 | README Proyek 4 | 15 bagian + tabel argumen |
| T34 | README induk (15.1, 15.2) | 11 bagian; semua link relatif menunjuk file yang ada (`ls` setiap path) |
| T35 | Review akhir (bagian 18) | Semua butir ✓ |
| T36 | Proyek 5: semua class materi + `Main` + expected (bagian 11) + README | `tools/verify.sh 05-singleton-logger-aplikasi` LULUS |
| T37 | Proyek 6: semua class materi + `Main` + expected (bagian 12) + README | `tools/verify.sh 06-factorymethod-ekspedisi-kurir` LULUS |
| T38 | Proyek 7: semua class materi + `Main` + expected (bagian 13) + README | `tools/verify.sh 07-builder-pizza-pesanan` LULUS |
| T39 | Perbarui README induk (Daftar Proyek, Struktur Repository, catatan Alur Belajar) lalu `tools/verify.sh` + kedua perintah T17 | `SEMUA LULUS`; 7 baris di Daftar Proyek; grep T17 kosong |
| — | **STOP 1** (16.1) | `gh auth status` login, `user.name` terisi |
| T40 | `git init` + commit bertahap (16.2) | 10 commit |
| T41 | Pemeriksaan 16.3 | grep kosong, status bersih |
| — | **STOP 2** | User menyetujui push |
| T43 | Push (16.4) | Repo online |
| T44 | Verifikasi clone (16.5) | `SEMUA LULUS` di folder clone |
| T45 | Perbarui baris Status di header `PLAN.md` sesuai hasil tanya-jawab (default: `SELESAI`), lalu commit & push | Status di GitHub sesuai |

Perintah T17 (jalankan dari root repository):
```bash
grep -rnwE "record|var" 0*/src
grep -rnE "case .*->" 0*/src
```

---

## 18. Review Akhir (Checklist)

- [ ] `tools/verify.sh` -> `SEMUA LULUS`.
- [ ] Output Proyek 1 sama dengan slide 7, 8, 25, 33.
- [ ] Checklist Singleton (slide 38): constructor private, satu instance static, `getInstance()` satu-satunya pintu, ada versi thread-safe, tugas asli class tetap ada.
- [ ] Checklist Factory Method (slide 39): parent punya `abstract create()`, setiap subclass mengembalikan product-nya, caller tidak menulis `new XxxSender()`, kanal baru = subclass baru.
- [ ] Checklist Builder (slide 40): nilai wajib di constructor Builder, method opsional `return this`, `build()` memvalidasi, constructor produk tidak public (package-private), Builder berupa class terpisah, tanpa setter.
- [ ] Setiap latihan punya soal, kunci, kode solusi (kecuali yang tertulis), dan expected output.
- [ ] Setiap README punya 15 bagian; urutan pembuatan class bisa diikuti dari nol.
- [ ] README induk memuat Alur Belajar Minggu 10 (tabel + diagram).
- [ ] Tidak ada konten slide 44–48 di file mana pun: `grep -rniE "self reflection|case [1-4]" --include=*.md 0*/ README.md` -> kosong.
- [ ] Diagram class di setiap README memuat semua class materi (termasuk package `model`) dengan anggota & relasi sesuai kode, memakai aturan 15.5.
- [ ] Project 05–07 terverifikasi `SEMUA LULUS`; README-nya memuat bagian 15.3 dengan bagian Latihan "belum ada".
- [ ] `tools/` dan file materi tidak ada di `git ls-files`; `PLAN.md` ada.
