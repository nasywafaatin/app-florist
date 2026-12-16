package florist;

public class KartuUcapan {
    private String pengirim;
    private String penerima;
    private String isiPesan;

    public KartuUcapan(String pengirim, String penerima, String isiPesan) {
        this.pengirim = pengirim;
        this.penerima = penerima;
        this.isiPesan = isiPesan;
    }

    public String formatKartu() {
        return "Untuk: " + penerima + " | Dari: " + pengirim + " | Pesan: \"" + isiPesan + "\"";
    }
}