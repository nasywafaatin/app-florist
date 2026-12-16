package florist;

public class KurirPengiriman {
    private String namaKurir;
    private String platNomor;
    private String statusKirim;

    public KurirPengiriman(String namaKurir, String platNomor) {
        this.namaKurir = namaKurir;
        this.platNomor = platNomor;
        this.statusKirim = "Menunggu Jadwal";
    }

    public void kirimPesanan(Pesanan pesanan) {
        if (!pesanan.isLunas()) {
            System.out.println("Pengiriman ditolak! Pesanan " + pesanan.getIdPesanan() + " belum lunas.");
            return;
        }
        this.statusKirim = "Dalam Pengiriman";
        System.out.println("Kurir " + namaKurir + " (" + platNomor + ") mengirim Pesanan "
                + pesanan.getIdPesanan() + " ke alamat: " + pesanan.getPelanggan().getAlamat());
    }

    public String getStatusKirim() { return statusKirim; }
}