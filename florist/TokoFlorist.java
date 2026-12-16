package florist;

import java.util.ArrayList;
import java.util.List;

public class TokoFlorist {
    private String namaToko;
    private List<ProdukBunga> katalogBunga;   // Aggregation
    private List<Pesanan> riwayatPesanan;     // Aggregation

    public TokoFlorist(String namaToko) {
        this.namaToko = namaToko;
        this.katalogBunga = new ArrayList<>();
        this.riwayatPesanan = new ArrayList<>();
    }

    public void tambahProduk(ProdukBunga produk) {
        katalogBunga.add(produk);
    }

    public void simpanPesanan(Pesanan pesanan) {
        riwayatPesanan.add(pesanan);
    }

    public void tampilkanKatalog() {
        System.out.println("\n=== KATALOG BUNGA " + namaToko.toUpperCase() + " ===");
        for (ProdukBunga bunga : katalogBunga) {
            // Dynamic Dispatch: memanggil implementasi subclass masing-masing
            bunga.tampilkanInfo();
        }
    }
}