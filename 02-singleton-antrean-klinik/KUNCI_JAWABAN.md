# Kunci Jawaban – Antrean Klinik (Singleton)

## Latihan 1 – Reset harian
**Ringkasan solusi:** Salin `after.PenomoranAntrean`, tambah field `LocalDate tanggalTerakhir`. Pada `ambilNomor(LocalDate hari)`, jika `hari` berbeda dari `tanggalTerakhir`, simpan hari baru dan reset `nomor` ke 0 sebelum menaikkan.
**File dibuat / diubah:**

| File | Aksi |
| --- | --- |
| `kuncijawaban/latihan1/PenomoranAntrean.java` | salinan after + field `tanggalTerakhir` + overload `ambilNomor(LocalDate)` |
| `kuncijawaban/latihan1/Latihan1Demo.java` | baru |

**Kode inti:**
```java
private LocalDate tanggalTerakhir;

public synchronized String ambilNomor(LocalDate hari) {
    if (!hari.equals(tanggalTerakhir)) {
        tanggalTerakhir = hari;
        nomor = 0;
    }
    nomor++;
    return String.format("A-%03d", nomor);
}
```
**Output:**
```
2026-12-21: A-001, A-002
2026-12-22: A-001
```
**Kaitan dengan materi:** Slide 10 (state hidup di dalam satu objek), slide 15 (state global bersama).
**Kesalahan umum:**
- Menambah method `reset()` publik yang dipanggil manual (seharusnya reset otomatis saat tanggal berganti).
- Lupa `synchronized` sehingga dua loket pada pergantian hari bisa race.

## Latihan 2 – Banyak poli
**Ringkasan solusi:** Tetap satu instance (Holder). Di dalamnya ada `Map` poli -> prefix dan `ConcurrentHashMap` poli -> counter. `ambilNomor(poli)` melempar `IllegalArgumentException` untuk poli tak dikenal, selain itu menaikkan counter milik poli tersebut.
**File dibuat / diubah:**

| File | Aksi |
| --- | --- |
| `kuncijawaban/latihan2/PenomoranAntrean.java` | baru (Holder + map prefix + map counter) |
| `kuncijawaban/latihan2/Latihan2Demo.java` | baru |

**Kode inti:**
```java
private final Map<String, String> prefix;
private final ConcurrentHashMap<String, AtomicInteger> counter;

public String ambilNomor(String poli) {
    String pref = prefix.get(poli);
    if (pref == null) throw new IllegalArgumentException("poli tidak dikenal: " + poli);
    AtomicInteger c = counter.computeIfAbsent(poli, k -> new AtomicInteger());
    return pref + "-" + String.format("%03d", c.incrementAndGet());
}
```
**Output:**
```
UMUM: A-001, A-002
GIGI: B-001
```
**Kaitan dengan materi:** Slide 5 (banyak client, satu objek), slide 14 (state perlu diamankan untuk thread).
**Kesalahan umum:**
- Membuat dua instance (satu per poli), padahal syaratnya tetap satu objek.
- Memakai `HashMap` biasa untuk counter yang diakses banyak thread.

## Latihan 3 – Eksperimen thread safety
**Ringkasan solusi:** `PenomoranTanpaSync` adalah salinan `after.PenomoranAntrean` tanpa `synchronized`, dengan isi `ambilNomor()` dibuat tiga langkah (`int n = nomor; Thread.yield(); nomor = n + 1;`) agar race mudah terlihat. Demo menjalankan skenario 5 loket x 20 pasien sebanyak 5 kali dan mencetak jumlah unik tiap percobaan.
**File dibuat / diubah:**

| File | Aksi |
| --- | --- |
| `kuncijawaban/latihan3/PenomoranTanpaSync.java` | salinan after tanpa synchronized, `ambilNomor()` tiga langkah + `Thread.yield()` |
| `kuncijawaban/latihan3/Latihan3Demo.java` | baru (5 x skenario ConcurrencyDemo) |

**Kode inti:**
```java
public String ambilNomor() {
    int n = nomor;
    Thread.yield();
    nomor = n + 1;
    return String.format("A-%03d", nomor);
}
```
**Output (jumlah unik bisa berbeda tiap run):**
```
Percobaan 1: 100 nomor, 97 unik
Percobaan 2: 100 nomor, 98 unik
Percobaan 3: 100 nomor, 97 unik
Percobaan 4: 100 nomor, 99 unik
Percobaan 5: 100 nomor, 96 unik
Tanpa synchronized, jumlah unik bisa kurang dari 100 dan berbeda setiap kali dijalankan.
```
**Kaitan dengan materi:** Slide 14 (lazy tidak aman untuk thread), slide 15 (biaya singleton).
**Penjelasan wajib:**
- Holder menjamin **satu instance** (instance aman).
- Tetapi `nomor++` bukan operasi atomik; baca-ubah-tulis bisa saling menimpa, sehingga **state** tidak aman tanpa `synchronized` atau `AtomicInteger`.
- Kesimpulan: "instance aman" dan "state aman" adalah dua hal yang berbeda.
**Kesalahan umum:**
- Menghapus `synchronized` tetapi tetap menulis `nomor++` satu baris, sehingga race jarang terlihat dan eksperimen terkesan selalu 100 unik.
- Menyimpulkan singleton otomatis aman untuk thread.

## Latihan 4 – Singleton yang bisa diuji
**Ringkasan solusi:** Buat interface `SumberNomor`. Salin `after.PenomoranAntrean` dan biarkan ia `implements SumberNomor`. `PapanDisplay` menerima `SumberNomor` lewat constructor, sehingga pengujian bisa memakai `FakeSumberNomor` (mengembalikan `TEST-999`) tanpa menyentuh state asli.
**File dibuat / diubah:**

| File | Aksi |
| --- | --- |
| `kuncijawaban/latihan4/SumberNomor.java` | baru (interface) |
| `kuncijawaban/latihan4/PenomoranAntrean.java` | salinan after + `implements SumberNomor` |
| `kuncijawaban/latihan4/PapanDisplay.java` | constructor menerima `SumberNomor` |
| `kuncijawaban/latihan4/FakeSumberNomor.java` | baru |
| `kuncijawaban/latihan4/Latihan4Demo.java` | baru |

**Kode inti:**
```java
public interface SumberNomor { String nomorTerakhir(); }

public class PapanDisplay {
    private final SumberNomor sumber;
    public PapanDisplay(SumberNomor sumber) { this.sumber = sumber; }
    public void tampilkan() { System.out.println("Display: " + sumber.nomorTerakhir()); }
}

public class FakeSumberNomor implements SumberNomor {
    public String nomorTerakhir() { return "TEST-999"; }
}
```
**Output:**
```
Display: TEST-999
Singleton asli: nomor terakhir belum ada
```
**Kaitan dengan materi:** Slide 15 (biaya singleton: dependensi tersembunyi, sulit diswap dengan fake; solusi: injeksi).
**Kesalahan umum:**
- Mengubah class materi `after.PapanDisplay` langsung (seharusnya salinan di package latihan).
- Menambahkan method reset/setter ke Singleton hanya agar bisa diuji.
