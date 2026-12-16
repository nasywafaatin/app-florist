package florist;

public class BungaSatuan extends ProdukBunga {
    private String warnaKelopak;
    private boolean butuhVas;

    public BungaSatuan(String kode, String nama, double hargaDasar, int stok, String warnaKelopak, boolean butuhVas) {
        super(kode, nama, hargaDasar, stok);
        this.warnaKelopak = warnaKelopak;
        this.butuhVas = butuhVas;
    }

    @Override
    public double hitungHargaJual() {
        // Tambah biaya vas Rp15.000 jika pembeli membutuhkan vas
        return butuhVas ? getHargaDasar() + 15000 : getHargaDasar();
    }

    @Override
    public String getDetailSpesifik() {
        return "Satuan (Warna: " + warnaKelopak + ", Vas: " + (butuhVas ? "Ya" : "Tidak") + ")";
    }
}