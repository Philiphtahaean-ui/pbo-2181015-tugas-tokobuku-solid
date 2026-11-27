public class BukuAudio extends Buku implements BisaDiunduh {
    private int durasiMenit;
    private int diskonPersen;

    public BukuAudio(String judul, String penulis, int harga, int durasiMenit, int diskonPersen) {
        super(judul, penulis, harga);
        this.durasiMenit = durasiMenit;
        this.diskonPersen = diskonPersen;
    }

    @Override
    public int hitungHargaAkhir() {
        return getHarga() * (100 - diskonPersen) / 100;
    }

    @Override
    public String keterangan() {
        return durasiMenit + " menit, diskon " + diskonPersen + "%";
    }

    @Override
    public String linkUnduh() {
        return "https://tokobuku.example/unduh/" + getJudul().toLowerCase().replace(' ', '-');
    }
}
