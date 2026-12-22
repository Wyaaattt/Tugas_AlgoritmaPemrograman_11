# Tugas Algoritma dan Pemrograman (Java)

Repositori ini berisi implementasi program Java untuk menyelesaikan soal pada [Tugas.pdf](Tugas.pdf) (batas pengumpulan: **22 Desember 2026, 23.00 WIB**).

## Daftar Berkas

| Berkas | Keterangan |
| :--- | :--- |
| [Tugas.pdf](Tugas.pdf) | Dokumen soal tugas |
| [SegitigaSikuSiku.java](SegitigaSikuSiku.java) | **Soal 1 (Point 40)** — Menampilkan pola segitiga angka 1–5 |
| [JumlahBilanganGenapGanjil.java](JumlahBilanganGenapGanjil.java) | **Soal 2 (Point 30)** — Menghitung banyak dan jumlah bilangan genap & ganjil (1–100) |
| [Peminjaman.java](Peminjaman.java) | **Soal 3 (Point 30)** — Program perhitungan lama sewa, denda, dan sisa pengembalian |

---

## Ringkasan Program

### 1. Segitiga Siku-Siku (`SegitigaSikuSiku.java`)
Menampilkan pola segitiga siku-siku berisi angka `1` sampai `5` menggunakan perulangan bersarang (`for`).

**Output:**
```text
 1
 2 2
 3 3 3
 4 4 4 4
 5 5 5 5 5
```

### 2. Jumlah Bilangan Genap dan Ganjil (`JumlahBilanganGenapGanjil.java`)
Melakukan iterasi dari `1` hingga `100` dengan pemeriksaan modulo (`i % 2 == 0`) untuk menghitung serta menampilkan:
- Banyak bilangan ganjil & genap
- Total jumlah bilangan ganjil & genap

### 3. Peminjaman dan Pengembalian (`Peminjaman.java`)
Program interaktif berbasis terminal (`Scanner`) untuk menghitung detail pengembalian pinjaman.

- **Input:**
  - `No. Nasabah`
  - `No. Peminjaman`
  - `Tgl. Peminjaman` (format `dd-MM-yyyy`)
  - `Jumlah Pinjaman`
  - `No. Pengembalian`
  - `Tgl. Pengembalian` (format `dd-MM-yyyy`)
  - `Jumlah Pengembalian`
- **Aturan Perhitungan:**
  - `Lama Sewa` = selisih hari antara `Tgl. Pengembalian` dan `Tgl. Peminjaman`.
  - `Denda` = `5%` dari `Jumlah Pinjaman` jika `Lama Sewa > 7` hari (selain itu `0`).
  - `Sisa` = `Jumlah Pengembalian - (Jumlah Pinjaman + Denda)`.
- **Validasi:**
  - Format tanggal divalidasi secara ketat (`setLenient(false)`).
  - Menolak input apabila `Tgl. Pengembalian` berada sebelum `Tgl. Peminjaman`.

---

## Cara Menjalankan

Pastikan **Java Development Kit (JDK)** sudah terpasang, lalu kompilasi dan jalankan masing-masing berkas dari direktori proyek:

```bash
# Soal 1
javac SegitigaSikuSiku.java && java SegitigaSikuSiku

# Soal 2
javac JumlahBilanganGenapGanjil.java && java JumlahBilanganGenapGanjil

# Soal 3
javac Peminjaman.java && java Peminjaman
```
