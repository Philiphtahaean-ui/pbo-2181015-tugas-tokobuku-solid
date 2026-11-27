public class BukuDigital extends Buku implements BisaDiunduh {
    private double ukuranMb;
    private int diskonPersen;

    public BukuDigital(String judul, String penulis, int harga, double ukuranMb, int diskonPersen) {
        super(judul, penulis, harga);
        this.ukuranMb = ukuranMb;
        this.diskonPersen = diskonPersen;
    }

    @Override
    public int hitungHargaAkhir() {
        return getHarga() * (100 - diskonPersen) / 100;
    }

    @Override
    public String keterangan() {
        return ukuranMb + " MB, diskon " + diskonPersen + "%";
    }

    @Override
    public String linkUnduh() {
        return "https://tokobuku.example/unduh/" + getJudul().toLowerCase().replace(' ', '-');
    }
}
