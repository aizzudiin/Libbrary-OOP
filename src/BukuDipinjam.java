import java.util.ArrayList;

/**
 * Class BukuDipinjam - Subclass dari Buku untuk menangani buku yang sedang dipinjam
 * Class ini mewarisi semua atribut dan method dari class Buku
 * dan menambahkan daftar peminjam untuk tracking siapa saja yang meminjam buku tersebut
 */
public class BukuDipinjam extends Buku {
    // ArrayList untuk menyimpan daftar anggota yang meminjam buku ini
    private ArrayList<Anggota> peminjam;

    /**
     * Constructor untuk membuat objek BukuDipinjam baru
     * @param ID ID unik untuk buku
     * @param Penulis Nama penulis buku
     * @param Judul Judul buku
     * @param Stok Jumlah stok buku yang tersedia
     */
    public BukuDipinjam(int ID, String Penulis, String Judul, int Stok) {
        super(ID, Penulis, Judul, Stok);
        // Inisialisasi ArrayList peminjam sebagai list kosong
        this.peminjam = new ArrayList<>();
    }

    /**
     * Method untuk mendapatkan daftar peminjam buku
     * @return ArrayList berisi daftar anggota yang meminjam buku
     */
    public ArrayList<Anggota> getPeminjam() {
        return peminjam;
    }

    /**
     * Method untuk mengatur daftar peminjam buku
     * @param peminjam ArrayList baru berisi daftar peminjam
     */
    public void setPeminjam(ArrayList<Anggota> peminjam) {
        this.peminjam = peminjam;
    }

    /**
     * Method override untuk menampilkan informasi buku beserta daftar peminjamnya
     * @return String berisi informasi buku dan daftar peminjam yang sudah diformat
     */
    @Override
    public String printInfo() {
        String str = "";
        // Loop melalui semua peminjam dan gabungkan nama mereka
        for (Anggota anggota : peminjam) {
            str += anggota.getNama() + ", ";
        }
        return "ID Buku\t:" + getID() + "\n" +
                "Judul Buku\t:" + getJudul() + "\n" +
                "Penulis\t:" + getPenulis() + "\n" +
                "Peminjam\t: " + str + "\n";
    }
}