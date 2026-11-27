import java.util.ArrayList;

/** Hanya menyimpan buku dan menghitung total; tidak mencetak apa pun. */
public class Keranjang {
    private ArrayList<Buku> isi = new ArrayList<>();

    public void tambah(Buku buku) {
        isi.add(buku);
    }

    public ArrayList<Buku> getIsi() {
        return isi;
    }

    public int hitungTotal() {
        int total = 0;
        for (Buku b : isi) {
            total += b.hitungHargaAkhir();
        }
        return total;
    }
}
