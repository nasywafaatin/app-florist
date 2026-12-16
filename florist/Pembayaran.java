package florist;

public interface Pembayaran {
    boolean prosesBayar(double jumlahTagihan);
    String getMetode();
}