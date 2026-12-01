# Algoritma dan Pemrograman Menggunakan Java dan Apache NetBeans IDE

> **Repositori Kode Sumber Resmi** pendamping Buku Ajar Berbasis *Outcome-Based Education* (OBE) karya **Murnawan**.

[![Java 21 LTS](https://img.shields.io/badge/Java-JDK%2017%2F21%20LTS-1B365D?logo=openjdk&logoColor=white)](https://adoptium.net/)
[![IDE](https://img.shields.io/badge/IDE-Apache%20NetBeans%20(Java%20with%20Ant)-0D6E6E)](https://netbeans.apache.org/)
[![Paradigma](https://img.shields.io/badge/Paradigma-Terstruktur%20Murni%20(Tanpa%20OOP%20%26%20ArrayList)-334155)](#batasan-paradigma)

---

## Tentang Repositori Ini

Repositori ini berisi **43 berkas kode sumber Java (`.java`) yang 100% telah diuji kompilasi (`javac`) dan eksekusi (`java`)** pada OpenJDK 21 LTS untuk seluruh **14 Bab (14 Pertemuan Efektif)** serta **Bank Soal UTS & UAS**:

- **14 Program Praktik Terbimbing** (`bab01` – `bab14`): `PraktikXX_*.java`
- **11 Program Studi Kasus Terapan & Mini-Proyek Terpadu** (`bab04` – `bab14`): `KasusXX_*.java`
- **14 Program Kunci Jawaban Tugas Pemrograman** (`bab01` – `bab14`): `KunciXX_*.java`
- **4 Program Solusi Bank Soal UTS & UAS** (`ujian`): Paket A & Paket B

## Batasan Paradigma

Seluruh kode dalam buku dan repositori ini mematuhi paradigma **pemrograman terstruktur/prosedural murni** untuk mahasiswa Semester 1:
- Tepat **1 `public class`** per berkas `.java` (tanpa class objek buatan sendiri, tanpa `extends`/`implements`).
- Modularisasi menggunakan *method* `static` dan struktur data *array* bawaan Java (`[]` dan `[][]`).
- **Tanpa** `ArrayList` maupun Java Collection Framework.

---

## Struktur Direktori (`src/`)

| Paket | Pertemuan | Topik Utama | Berkas Sumber |
| :--- | :---: | :--- | :--- |
| `src/bab01/` | 1 | *Computational Thinking*, Algoritma, & Java NetBeans | `Praktik01_KartuProfilDigital.java`, `Kunci01_StrukJadwalMahasiswa.java` |
| `src/bab02/` | 2 | Representasi Algoritma (*Pseudocode*, *Flowchart*, *Trace Table*) | `Praktik02_TarifOngkirKurir.java`, `Kunci02_EstimasiWaktuUnduh.java` |
| `src/bab03/` | 3 | Tipe Data Primitif, Variabel, Konstanta, & *Casting* | `Praktik03_KecepatanUnduhDanEV.java`, `Kunci03_KonversiSuhuDanDaya.java` |
| `src/bab04/` | 4 | Operator, Ekspresi, & I/O Interaktif (`Scanner`, `printf`) | `Praktik04_*`, `Kasus04_CheckoutPesanAntar.java`, `Kunci04_*` |
| `src/bab05/` | 5 | Percabangan `if`, `if-else`, *Nested If*, & *Debugging* Visual | `Praktik05_*`, `Kasus05_KualitasUdaraDanPromo.java`, `Kunci05_*` |
| `src/bab06/` | 6 | `switch-case` Klasik, *Enhanced* `switch` (`->`), & *Ternary* | `Praktik06_*`, `Kasus06_TiketDigitalStreaming.java`, `Kunci06_*` |
| `src/bab07/` | 7 | Perulangan Dasar (`for`, `while`, `do-while`) & *Watches* | `Praktik07_*`, `Kasus07_OtpDanEWallet.java`, `Kunci07_*` |
| `src/bab08/` | 9 | Perulangan Bersarang (*Nested Loop*) & Pola/Grid | `Praktik08_*`, `Kasus08_PetaSlotParkirDanSkor.java`, `Kunci08_*` |
| `src/bab09/` | 10 | Pemrograman Modular *Method* `static` & Rekursi | `Praktik09_*`, `Kasus09_SistemModularIPS.java`, `Kunci09_*` |
| `src/bab10/` | 11 | *Array* Satu Dimensi (`[]`) & *Array* Paralel | `Praktik10_*`, `Kasus10_AnalisisNilaiDanHistogram.java`, `Kunci10_*` |
| `src/bab11/` | 12 | *Array* Dua Dimensi (`[][]`) & Operasi Matriks | `Praktik11_*`, `Kasus11_RekapGeraiCoffeeShop.java`, `Kunci11_*` |
| `src/bab12/` | 13 | Pengolahan Teks (`String`, `char[]`) & *Parsing* CSV | `Praktik12_*`, `Kasus12_PasswordDanValidasiNIM.java`, `Kunci12_*` |
| `src/bab13/` | 14 | Algoritma Pencarian (*Linear Search* & *Binary Search*) | `Praktik13_*`, `Kasus13_PencarianKatalogSKU.java`, `Kunci13_*` |
| `src/bab14/` | 15 | Algoritma Pengurutan (*Sorting*) & Mini-Proyek Terpadu | `Praktik14_*`, `Kasus14_MiniProyekAnalitikAkademik.java`, `Kunci14_*` |
| `src/ujian/` | 8 & 16 | Solusi Bank Soal UTS & UAS (Paket A & Paket B) | `UtsPaketA_*`, `UtsPaketB_*`, `UasPaketA_*`, `UasPaketB_*` |

---

## Cara Menggunakan di Apache NetBeans IDE (*Java with Ant*)

1. Unduh repositori ini (*Code → Download ZIP* atau jalankan `git clone https://github.com/murnawan-lab/buku-algoritma-java-obe.git`).
2. Buka **Apache NetBeans IDE** → **File → New Project**.
3. Pilih **Categories:** `Java with Ant` → **Projects:** `Java Application` → **Next**.
4. Beri nama proyek (misalnya `BukuAlgoritmaJava`), hapus centang **Create Main Class**, lalu klik **Finish**.
5. Salin seluruh folder paket (`bab01` s.d. `bab14` dan `ujian`) dari folder `src/` repositori ini ke dalam folder `src/` proyek NetBeans Anda.
6. Klik kanan berkas `.java` yang ingin dijalankan, lalu pilih **Run File** (`Shift + F6`).

## Kompilasi & Pengujian Cepat via Terminal

```bash
mkdir -p build
javac -encoding UTF-8 -d build src/bab*/*.java src/ujian/*.java
java -cp build bab01.Praktik01_KartuProfilDigital
```

---

## Lisensi & Sitasi

Silakan gunakan dan bagikan untuk keperluan pembelajaran di perguruan tinggi dengan tetap mencantumkan sumber:
> Murnawan. (2026). *Algoritma dan Pemrograman Menggunakan Java dan Apache NetBeans IDE: Buku Ajar Berbasis Outcome-Based Education (OBE)*.
