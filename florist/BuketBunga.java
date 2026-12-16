package florist;

public class BuketBunga extends ProdukBunga implements Diskonable {
    private String ukuranBuket; // Small, Medium, Large
    private int jumlahTangkai;

    public BuketBunga(String kode, String nama, double hargaDasar, int stok, String ukuranBuket, int jumlahTangkai) {
        super(kode, nama, hargaDasar, stok);
        this.ukuranBuket = ukuranBuket;
        this.jumlahTangkai = jumlahTangkai;
    }

    @Override
    public double hitungDiskon() {
        // Diskon 10% khusus buket ukuran Large
        if (ukuranBuket.equalsIgnoreCase("Large")) {
            return getHargaDasar() * 0.10;
        }
        return 0;
    }

    @Override
    public double hitungHargaJual() {
        double biayaRangkai = 25000;
        return (getHargaDasar() + biayaRangkai) - hitungDiskon();
    }

    @Override
    public String getDetailSpesifik() {
        return "Buket " + ukuranBuket + " (" + jumlahTangkai + " tangkai, Diskon: Rp" + (int) hitungDiskon() + ")";
    }
}