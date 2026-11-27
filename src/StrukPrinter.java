public class StrukPrinter {
    private static final int LEBAR = 41;

    public void cetakKeranjang(String judul, Keranjang keranjang) {
        System.out.println(garisJudul(judul, '='));
        for (Buku b : keranjang.getIsi()) {
            System.out.println(b.getJudul() + " (" + b.getPenulis() + ")");
            System.out.println("  Harga       : " + Buku.formatRupiah(b.getHarga()));
            System.out.println("  Keterangan  : " + b.keterangan());
            System.out.println("  Harga akhir : " + Buku.formatRupiah(b.hitungHargaAkhir()));
        }
        System.out.println("-".repeat(LEBAR));
        System.out.println("Total belanja : " + Buku.formatRupiah(keranjang.hitungTotal()));
    }

    public void cetakPembayaran(int totalBelanja, MetodeBayar[] pilihan) {
        System.out.println(garisJudul("PEMBAYARAN", '-'));
        for (MetodeBayar m : pilihan) {
            System.out.printf("%-20s : %s%n", m.nama(), Buku.formatRupiah(m.totalBayar(totalBelanja)));
        }
    }

    private String garisJudul(String teks, char pengisi) {
        String isi = " " + teks + " ";
        int sisa = LEBAR - isi.length();
        int kiri = sisa / 2;
        int kanan = sisa - kiri;
        return String.valueOf(pengisi).repeat(kiri) + isi + String.valueOf(pengisi).repeat(kanan);
    }
}
