package florist;

import java.util.ArrayList;
import java.util.List;

public class Pesanan {
    private String idPesanan;
    private Pelanggan pelanggan;                  // Association
    private List<ItemPesanan> daftarItem;         // Composition
    private KartuUcapan kartuUcapan;              // Composition
    private boolean lunas;

    public Pesanan(String idPesanan, Pelanggan pelanggan, String pengirim, String penerima, String pesanKartu) {
        this.idPesanan = idPesanan;
        this.pelanggan = pelanggan;
        this.daftarItem = new ArrayList<>();
        // Composition: KartuUcapan diciptakan di dalam lifecycle Pesanan
        this.kartuUcapan = new KartuUcapan(pengirim, penerima, pesanKartu);
        this.lunas = false;
    }

    public void tambahItem(ProdukBunga produk, int qty) {
        produk.kurangiStok(qty);
        daftarItem.add(new ItemPesanan(produk, qty));
    }

    public double hitungTotalTagihan() {
        double total = 0;
        for (ItemPesanan item : daftarItem) {
            total += item.hitungSubtotal();
        }
        return total;
    }

    // Dependency pada interface Pembayaran (Strategy Pattern)
    public void bayar(Pembayaran metodePembayaran) {
        System.out.println("\n--- Proses Pembayaran (" + metodePembayaran.getMetode() + ") ---");
        if (metodePembayaran.prosesBayar(hitungTotalTagihan())) {
            this.lunas = true;
        }
    }

    public String getIdPesanan() { return idPesanan; }
    public Pelanggan getPelanggan() { return pelanggan; }
    public boolean isLunas() { return lunas; }

    public void cetakStruk() {
        System.out.println("==================================================");
        System.out.println("STRUK PESANAN : " + idPesanan);
        System.out.println("Pelanggan     : " + pelanggan.getNama() + " (" + pelanggan.getNoTelepon() + ")");
        System.out.println("Kartu Ucapan  : " + kartuUcapan.formatKartu());
        System.out.println("--------------------------------------------------");
        for (ItemPesanan item : daftarItem) {
            System.out.printf("- %-20s x%d = Rp%,10.0f%n",
                    item.getProduk().getNamaProduk(), item.getKuantitas(), item.hitungSubtotal());
        }
        System.out.println("--------------------------------------------------");
        System.out.printf("TOTAL TAGIHAN : Rp%,.0f%n", hitungTotalTagihan());
        System.out.println("STATUS BAYAR  : " + (lunas ? "LUNAS" : "BELUM LUNAS"));
        System.out.println("==================================================");
    }
}