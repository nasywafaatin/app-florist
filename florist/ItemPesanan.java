package florist;

public class ItemPesanan {
    private ProdukBunga produk;
    private int kuantitas;

    public ItemPesanan(ProdukBunga produk, int kuantitas) {
        this.produk = produk;
        this.kuantitas = kuantitas;
    }

    public ProdukBunga getProduk() { return produk; }
    public int getKuantitas() { return kuantitas; }

    public double hitungSubtotal() {
        return produk.hitungHargaJual() * kuantitas;
    }
}