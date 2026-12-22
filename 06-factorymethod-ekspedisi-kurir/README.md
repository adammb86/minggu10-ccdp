# Factory Method – Ekspedisi Kurir

Factory Method adalah creational pattern ketika kelas induk punya method `create()` abstract, dan setiap subclass memutuskan objek yang akan dibuat. Domain: pengiriman paket lewat JNE, J&T, atau SiCepat; belakangan ditambah AnterAja.

## Posisi di Alur Belajar

Contoh tambahan setelah Tahap 6 (Factory Method) pada Alur Belajar Minggu 10 (lihat [../README.md](../README.md)). Proyek ini belum punya latihan; latihan Factory Method ada di proyek `01-ccdp-week10-creational` dan `03-factorymethod-pembayaran`.

## Masalah (Before)

Pilihan kurir tersebar di banyak method; menambah AnterAja berarti mengedit semua salinan if/else:

```java
public void kirim(Paket p, String kode) {
    if (kode.equals("jne"))
        new JneKurir().kirim(p);
    else if (kode.equals("jnt"))
        new JntKurir().kirim(p);
    else if (kode.equals("sicepat"))
        new SicepatKurir().kirim(p);
    else if (kode.equals("anteraja"))
        new AnterajaKurir().kirim(p);
}
// blok yang sama disalin di lacak()
```

Output `before.BeforeDemo`:

```
[JNE] kirim INV-101 ke Jalan Merdeka 1
[SiCepat] kirim INV-101 ke Jalan Merdeka 1
[J&T] lacak INV-101: dalam perjalanan
```

## Solusi (After)

```java
public abstract class Pengiriman {
    protected abstract Kurir create();

    public void kirimPaket(Paket p) {
        create().kirim(p);
    }
}

public class AnterajaPengiriman extends Pengiriman {
    protected Kurir create() {
        return new AnterajaKurir();
    }
}
```

Output `factorymethod.FactoryMethodDemo`:

```
[JNE] kirim INV-101 ke Jalan Merdeka 1
[J&T] kirim INV-101 ke Jalan Merdeka 1
[SiCepat] kirim INV-101 ke Jalan Merdeka 1
[AnterAja] kirim INV-101 ke Jalan Merdeka 1
```

## Tambah AnterAja: Before vs Simple Factory vs Factory Method

| Versi | File baru | File lama diedit | Method diedit |
| --- | --- | --- | --- |
| Before (`KirimServiceBefore`) | 1 (`AnterajaKurir`) | 1 | 2 (`kirim`, `lacak`) |
| Simple Factory (`KurirFactory`) | 1 (`AnterajaKurir`) | 1 | 1 (`create`) |
| Factory Method (`Pengiriman` + subclasses) | 2 (`AnterajaKurir`, `AnterajaPengiriman`) | 0 | 0 |

Factory Method menukar edit dengan class tambahan: kurir baru tidak menyentuh kode yang sudah teruji (slide 23).

## Diagram Class

```mermaid
classDiagram
    class Paket {
        -id : String
        -alamat : String
        +Paket(id, alamat)
        +getId() String
        +getAlamat() String
    }
    class Kurir {
        <<interface>>
        +kirim(paket: Paket)
        +lacak(paket: Paket)
    }
    class JneKurir {
        +kirim(paket: Paket)
        +lacak(paket: Paket)
    }
    class JntKurir {
        +kirim(paket: Paket)
        +lacak(paket: Paket)
    }
    class SicepatKurir {
        +kirim(paket: Paket)
        +lacak(paket: Paket)
    }
    class AnterajaKurir {
        +kirim(paket: Paket)
        +lacak(paket: Paket)
    }
    class Pengiriman {
        <<abstract>>
        #create() Kurir
        +kirimPaket(p: Paket)
    }
    class JnePengiriman {
        #create() Kurir
    }
    class JntPengiriman {
        #create() Kurir
    }
    class SicepatPengiriman {
        #create() Kurir
    }
    class AnterajaPengiriman {
        #create() Kurir
    }
    class KurirFactory {
        +create(kode: String)$ Kurir
    }
    class KirimServiceBefore {
        +kirim(p: Paket, kode: String)
        +lacak(p: Paket, kode: String)
    }
    JneKurir ..|> Kurir
    JntKurir ..|> Kurir
    SicepatKurir ..|> Kurir
    AnterajaKurir ..|> Kurir
    JnePengiriman --|> Pengiriman
    JntPengiriman --|> Pengiriman
    SicepatPengiriman --|> Pengiriman
    AnterajaPengiriman --|> Pengiriman
    Pengiriman ..> Kurir : creates
    Pengiriman ..> Paket
    KurirFactory ..> Kurir : creates
    KirimServiceBefore ..> Kurir : creates
    KirimServiceBefore ..> Paket
    Kurir ..> Paket
```

## Diagram Alur

```mermaid
flowchart TD
    P[Paket INV-101] --> K[AnterajaPengiriman.kirimPaket]
    K --> C[create menghasilkan AnterajaKurir]
    C --> O[cetak AnterAja kirim INV-101 ke Jalan Merdeka 1]
```

## Pemetaan Komponen

| Peran pattern | Class |
| --- | --- |
| Product | `product.Kurir` (interface) |
| Concrete product | `JneKurir`, `JntKurir`, `SicepatKurir`, `AnterajaKurir` |
| Creator | `factorymethod.Pengiriman` (abstract) |
| Concrete creator | `JnePengiriman`, `JntPengiriman`, `SicepatPengiriman`, `AnterajaPengiriman` |

## Struktur Folder

```
src/
├── Main.java
├── model/          Paket
├── product/        Kurir, JneKurir, JntKurir, SicepatKurir, AnterajaKurir
├── before/         KirimServiceBefore, BeforeDemo
├── simplefactory/  KurirFactory, SimpleFactoryDemo
└── factorymethod/  Pengiriman, JnePengiriman, JntPengiriman, SicepatPengiriman, AnterajaPengiriman, FactoryMethodDemo
```

## Urutan Pembuatan Class (Buat Ulang dari Nol)

### Persiapan

`File > New > Project...` -> Java -> Build system IntelliJ -> JDK 25 -> tentukan Location -> hapus centang *Add sample code* -> buat package `model`, `product`, dst.

### Langkah 2 – Paket

**File:** `src/model/Paket.java`

**Kenapa sekarang:** semua demo butuh data paket.

**Tulis:**

```java
package model;

public class Paket {
    private String id;
    private String alamat;

    public Paket(String id, String alamat) {
        this.id = id;
        this.alamat = alamat;
    }

    public String getId() {
        return id;
    }

    public String getAlamat() {
        return alamat;
    }
}
```

**Cek:** kompilasi tanpa error.

### Langkah 3 – Kurir (product dibuat pertama)

**File:** `src/product/Kurir.java`

**Kenapa sekarang:** semua versi bergantung pada product.

**Tulis:**

```java
package product;

import model.Paket;

public interface Kurir {
    void kirim(Paket paket);

    void lacak(Paket paket);
}
```

**Cek:** kompilasi tanpa error.

### Langkah 4 – Tiga concrete product

**File:** `src/product/JneKurir.java`, `JntKurir.java`, `SicepatKurir.java`

**Kenapa sekarang:** tiga kurir awal.

**Tulis:** masing-masing `implements Kurir`: kirim mencetak `[<label>] kirim <id> ke <alamat>`, lacak mencetak `[<label>] lacak <id>: dalam perjalanan`. Label: `JNE`, `J&T`, `SiCepat`.

**Cek:** kompilasi tanpa error.

### Langkah 5 – KirimServiceBefore (2 method x 3 kode) -> BeforeDemo

**File:** `src/before/*`

**Kenapa sekarang:** memperlihatkan if/else yang disalin di dua method (versi sementara: jne, jnt, sicepat).

**Tulis:** `kirim` dan `lacak` dengan if/else yang sama untuk 3 kode tersebut; kode tak dikenal tidak mencetak apa pun; demo memanggil `kirim(p, "jne")`, `kirim(p, "sicepat")`, `lacak(p, "jnt")`.

**Cek:** Run -> 3 baris jalan.

### Langkah 6 – [Kebutuhan baru] AnterajaKurir + cabang anteraja di 2 method

**File:** `src/product/AnterajaKurir.java` + `src/before/KirimServiceBefore.java` (2 method)

**Kenapa sekarang:** mensimulasikan kurir baru: 1 file baru + 2 method diedit.

**Tulis:** `AnterajaKurir` dengan label `AnterAja`; tambah `else if (kode.equals("anteraja")) new AnterajaKurir()....` di kedua method.

**Cek:** output final. *Berapa file lama yang kamu edit?* Jawaban: 1 file, 2 method.

### Langkah 7 – KurirFactory -> SimpleFactoryDemo

**File:** `src/simplefactory/*`

**Kenapa sekarang:** semua `new` dipindah ke satu method (slide 20).

**Tulis:**

```java
package simplefactory;

import product.AnterajaKurir;
import product.JneKurir;
import product.JntKurir;
import product.Kurir;
import product.SicepatKurir;

public class KurirFactory {
    public static Kurir create(String kode) {
        switch (kode) {
            case "jne": return new JneKurir();
            case "jnt": return new JntKurir();
            case "sicepat": return new SicepatKurir();
            case "anteraja": return new AnterajaKurir();
            default: throw new IllegalArgumentException("kurir tidak dikenal: " + kode);
        }
    }
}
```

Demo: kirim dengan `jne` dan `sicepat`, lalu try `create("tiki")` catch -> `"Error: " + e.getMessage()`.

**Cek:** 4 kode tersedia; kode salah gagal cepat dengan exception.

### Langkah 8 – Pengiriman (abstract creator)

**File:** `src/factorymethod/Pengiriman.java`

**Kenapa sekarang:** induk yang memegang alur; subclass yang memilih kurir.

**Tulis:**

```java
package factorymethod;

import model.Paket;
import product.Kurir;

public abstract class Pengiriman {
    protected abstract Kurir create();

    public void kirimPaket(Paket p) {
        create().kirim(p);
    }
}
```

**Cek:** kompilasi tanpa error.

### Langkah 9 – Tiga concrete creator -> FactoryMethodDemo (tanpa AnterAja dulu)

**File:** `src/factorymethod/JnePengiriman.java`, `JntPengiriman.java`, `SicepatPengiriman.java`, `FactoryMethodDemo.java`

**Kenapa sekarang:** tiga subclass awal; AnterAja menyusul di langkah 10.

**Tulis:** masing-masing `extends Pengiriman` dengan `create()` mengembalikan kurir pasangannya; demo dengan array berisi 3 pengiriman.

**Cek:** 3 baris output.

### Langkah 10 – [Kebutuhan baru] AnterajaPengiriman + tambah ke array

**File:** `src/factorymethod/AnterajaPengiriman.java` + `FactoryMethodDemo.java` (array)

**Kenapa sekarang:** kurir baru = class baru, 0 class lama diedit.

**Tulis:** `AnterajaPengiriman extends Pengiriman` dengan `create()` mengembalikan `new AnterajaKurir()`; tambah `new AnterajaPengiriman()` ke array demo.

**Cek:** output final 4 baris. *Berapa file lama yang kamu edit?* Jawaban: 0.

**Checkpoint:** output `FactoryMethodDemo` sesuai; pembuatan berada di satu `create()` per subclass.

### Langkah 11 – Main

**File:** `src/Main.java`

**Kenapa sekarang:** merangkai semua demo.

**Tulis:** judul + demo berurutan: `=== Before ===`, `=== Simple Factory ===`, `=== Factory Method ===`, dengan baris kosong setelah tiap demo.

**Cek:** Run -> semua demo tampil berurutan.

## Cara Menjalankan

**IntelliJ:** klik kanan class demo (mis. `factorymethod.FactoryMethodDemo`) > Run.

**Terminal:**

```bash
export JAVA_HOME="/Applications/IntelliJ IDEA.app/Contents/jbr/Contents/Home"
export PATH="$JAVA_HOME/bin:$PATH"
javac -d out $(find src -name "*.java")
java -cp out factorymethod.FactoryMethodDemo
java -cp out Main
```

## Contoh Output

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

## Checklist Pattern

Factory Method (slide 39):

- [x] Parent punya `abstract create()` -> `Pengiriman.create()`
- [x] Setiap subclass mengembalikan product-nya -> `AnterajaPengiriman` -> `AnterajaKurir`, dst.
- [x] Caller tidak menulis `new XxxKurir()` -> ditulis di `create()` subclass
- [x] Kurir baru = subclass baru, file lama diedit 0

## Kelebihan & Biaya

Pemanggil tidak perlu tahu class kurir yang sebenarnya; kurir baru menambah satu pasang class tanpa mengubah yang lama (slide 26). Biaya: satu creator ekstra per produk, lebih banyak class untuk dibaca dan diuji, dan berlebihan bila hanya ada satu jenis kurir.

## Kapan Tidak Dipakai

Bila hanya ada satu kurir, Factory Method berlebihan. Bila pilihan cuma by-string dan jarang berubah, `KurirFactory` (Simple Factory) cukup. Untuk kontras lengkapnya lihat tabel `Tambah AnterAja` di atas.

## Latihan

Belum ada latihan di proyek ini. Latihan Factory Method tersedia di proyek `01-ccdp-week10-creational` dan `03-factorymethod-pembayaran`.
