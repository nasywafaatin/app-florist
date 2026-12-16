package florist;

public class Tunai implements Pembayaran {
    private double uangDiterima;

    public Tunai(double uangDiterima) {
        this.uangDiterima = uangDiterima;
    }

    @Override
    public boolean prosesBayar(double jumlahTagihan) {
        if (uangDiterima >= jumlahTagihan) {
            double kembalian = uangDiterima - jumlahTagihan;
            System.out.printf("Pembayaran Tunai Berhasil! Kembalian: Rp%,.0f%n", kembalian);
            return true;
        }
        System.out.println("Pembayaran Tunai Gagal: Uang tidak mencukupi.");
        return false;
    }

    @Override
    public String getMetode() {
        return "Tunai (Cash)";
    }
}