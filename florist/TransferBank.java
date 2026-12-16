package florist;

public class TransferBank implements Pembayaran {
    private String namaBank;
    private String nomorReferensi;

    public TransferBank(String namaBank, String nomorReferensi) {
        this.namaBank = namaBank;
        this.nomorReferensi = nomorReferensi;
    }

    @Override
    public boolean prosesBayar(double jumlahTagihan) {
        System.out.printf("Verifikasi Transfer %s (Ref: %s) sebesar Rp%,.0f -> BERHASIL.%n",
                namaBank, nomorReferensi, jumlahTagihan);
        return true;
    }

    @Override
    public String getMetode() {
        return "Transfer Bank (" + namaBank + ")";
    }
}