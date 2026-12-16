package florist;

public class MainApp {
    public static void main(String[] args) {
        // ALUR BISNIS 1: Inisialisasi Toko & Katalog Bunga
        TokoFlorist toko = new TokoFlorist("Faatin Bloom & Co.");
        
        ProdukBunga mawarMerah = new BungaSatuan("BS-01", "Mawar Merah Holland", 25000, 30, "Merah", true);
        ProdukBunga tulipKuning = new BungaSatuan("BS-02", "Tulip Kuning", 35000, 20, "Kuning", false);
        ProdukBunga buketWisuda = new BuketBunga("BK-01", "Buket Graduation", 250000, 10, "Large", 15);
        ProdukBunga buketPastel = new BuketBunga("BK-02", "Buket Soft Pastel", 150000, 15, "Medium", 8);

        toko.tambahProduk(mawarMerah);
        toko.tambahProduk(tulipKuning);
        toko.tambahProduk(buketWisuda);
        toko.tambahProduk(buketPastel);

        toko.tampilkanKatalog();

        // ALUR BISNIS 2: Pembuatan Pesanan & Kustomisasi Kartu Ucapan
        Pelanggan p1 = new Pelanggan("CUST-01", "Zaki Pratama", "08123456789", "Jl. Raya ITS Sukolilo, Surabaya");
        Pesanan pesanan1 = new Pesanan("ORD-2026-001", p1, "Zaki", "Nasywa", "Selamat atas pencapaiannya!");

        pesanan1.tambahItem(buketWisuda, 1);
        pesanan1.tambahItem(mawarMerah, 2);
        toko.simpanPesanan(pesanan1);

        pesanan1.cetakStruk();

        // ALUR BISNIS 3: Pembayaran (Strategy Pattern) & Pengiriman Kurir
        Pembayaran metodeTransfer = new TransferBank("BCA", "TRX998877");
        pesanan1.bayar(metodeTransfer);

        KurirPengiriman kurir = new KurirPengiriman("Mas Budi", "L 1234 AB");
        kurir.kirimPesanan(pesanan1);

        // Cek update stok akhir di katalog
        toko.tampilkanKatalog();
    }
}