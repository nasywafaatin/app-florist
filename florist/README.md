# Faatin Bloom & Co. — Sistem Manajemen & Transaksi Toko Bunga

Proyek Ujian Akhir Semester (UAS) Praktikum Pemrograman Berbasis Objek (PBO). Aplikasi berbasis Java ini mensimulasikan operasional toko bunga yang mencakup manajemen katalog & stok produk, pemesanan beserta kartu ucapan, perhitungan diskon, pemrosesan pembayaran, hingga pengiriman kurir.

**Identitas Mahasiswa:**
- **Nama:** Nasywa Faatin Arieta
- **NRP:** 3125600021
- **Kelas:** D4 Teknik Informatika A — Politeknik Elektronika Negeri Surabaya (PENS)

---

## Struktur Proyek (`package florist`)

Proyek ini terdiri dari **12 class** dan **2 interface** (total 14 file):

- `ProdukBunga.java` *(Abstract Class)* — Kerangka dasar produk bunga, pengelolaan stok, dan info katalog.
- `BungaSatuan.java` — Subclass bunga per tangkai dengan opsi tambahan vas.
- `BuketBunga.java` — Subclass rangkaian buket yang mengimplementasikan diskon khusus ukuran *Large*.
- `Diskonable.java` *(Interface)* — Kontrak perhitungan potongan harga (`hitungDiskon()`).
- `Pembayaran.java` *(Interface)* — Kontrak metode pembayaran sebagai inti **Strategy Pattern**.
- `Tunai.java` — Implementasi pembayaran uang tunai beserta perhitungan kembalian.
- `TransferBank.java` — Implementasi pembayaran transfer bank beserta nomor referensi.
- `Pelanggan.java` — Menyimpan data pembeli dan alamat pengiriman.
- `KartuUcapan.java` — Menyimpan pengirim, penerima, dan pesan kartu ucapan (*Composition* dengan `Pesanan`).
- `ItemPesanan.java` — Menyimpan detail produk dan kuantitas per item belanja.
- `Pesanan.java` — Mengelola transaksi utama, perhitungan tagihan, status pembayaran, dan cetak struk.
- `KurirPengiriman.java` — Mengatur pengiriman pesanan setelah status transaksi lunas.
- `TokoFlorist.java` — Mengelola katalog produk dan riwayat pesanan menggunakan `ArrayList`.
- `MainApp.java` — Titik awal eksekusi program yang menjalankan simulasi seluruh alur bisnis.

---

## Konsep PBO yang Diterapkan

1. **Encapsulation:** Seluruh atribut menggunakan akses `private` dengan kontrol perubahan stok melalui `kurangiStok()` yang dilengkapi validasi `IllegalArgumentException`.
2. **Abstraction & Inheritance:** `ProdukBunga` diwarisi oleh `BungaSatuan` dan `BuketBunga`.
3. **Polymorphism (Dynamic Dispatch):** Pemanggilan `hitungHargaJual()` pada daftar produk dan `prosesBayar()` pada transaksi pembayaran dieksekusi secara dinamis saat *runtime*.
4. **Design Pattern (Strategy Pattern):** Penggunaan interface `Pembayaran` memungkinkan penambahan atau pergantian metode bayar (`Tunai` / `TransferBank`) tanpa memodifikasi class `Pesanan`.
5. **Class Relationships:** Menerapkan *Composition* (`Pesanan` – `KartuUcapan` & `ItemPesanan`), *Aggregation* (`TokoFlorist` – `ProdukBunga` & `Pesanan`), *Association* (`Pesanan` – `Pelanggan`), dan *Dependency* (`KurirPengiriman` – `Pesanan`).

---

## Cara Menjalankan Program

1. Buka terminal / Command Prompt (CMD) dan arahkan ke direktori utama proyek:
   ```bash
   cd "D:\Prak OOP\UAS OOP"