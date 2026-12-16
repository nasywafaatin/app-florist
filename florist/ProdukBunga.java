package florist;

public abstract class ProdukBunga {
    private String kodeProduk;
    private String namaProduk;
    private double hargaDasar;
    private int stok;

    public ProdukBunga(String kodeProduk, String namaProduk, double hargaDasar, int stok) {
        this.kodeProduk = kodeProduk;
        this.namaProduk = namaProduk;
        this.hargaDasar = hargaDasar;
        this.stok = stok;
    }

    public String getKodeProduk() { return kodeProduk; }
    public String getNamaProduk() { return namaProduk; }
    public double getHargaDasar() { return hargaDasar; }
    public int getStok() { return stok; }

    public void kurangiStok(int jumlah) {
        if (jumlah <= stok) {
            this.stok -= jumlah;
        } else {
            throw new IllegalArgumentException("Stok " + namaProduk + " tidak mencukupi!");
        }
    }

    // Abstract methods untuk Dynamic Dispatch
    public abstract double hitungHargaJual();
    public abstract String getDetailSpesifik();

    public void tampilkanInfo() {
        System.out.printf("[%s] %-22s | Harga Jual: Rp%,10.0f | Stok: %2d | %s%n",
                kodeProduk, namaProduk, hitungHargaJual(), stok, getDetailSpesifik());
    }
}