/**
 * Class Buku - Class untuk menyimpan informasi buku dan mengelola stok buku
 * Class ini menangani data buku seperti ID, penulis, judul, dan stok
 * serta menyediakan method untuk mengelola peminjaman dan pengembalian
 */
public class Buku {
    
    // Atribut untuk menyimpan ID unik buku
    private int ID;
    // Atribut untuk menyimpan nama penulis buku
    private String Penulis;
    // Atribut untuk menyimpan judul buku
    private String Judul;
    // Atribut untuk menyimpan jumlah stok buku yang tersedia
    private int Stok;
    
    /**
     * Constructor untuk membuat objek Buku baru
     * @param ID ID unik untuk buku
     * @param Penulis Nama penulis buku
     * @param Judul Judul buku
     * @param Stok Jumlah stok buku yang tersedia
     */
    public Buku(int ID, String Penulis, String Judul, int Stok) {
        this.ID = ID;
        this.Penulis = Penulis;
        this.Judul = Judul;
        this.Stok = Stok;
    }

    /**
     * Method untuk mendapatkan ID buku
     * @return ID buku
     */
    public int getID() {
        return ID;
    }

    /**
     * Method untuk mengatur ID buku
     * @param ID ID baru untuk buku
     */
    public void setID(int ID) {
        this.ID = ID;
    }

    /**
     * Method untuk mendapatkan nama penulis buku
     * @return nama penulis buku
     */
    public String getPenulis() {
        return Penulis;
    }

    /**
     * Method untuk mengatur nama penulis buku
     * @param Penulis nama penulis baru untuk buku
     */
    public void setPenulis(String Penulis) {
        this.Penulis = Penulis;
    }

    /**
     * Method untuk mendapatkan judul buku
     * @return judul buku
     */
    public String getJudul() {
        return Judul;
    }

    /**
     * Method untuk mengatur judul buku
     * @param Judul judul baru untuk buku
     */
    public void setJudul(String Judul) {
        this.Judul = Judul;
    }

    /**
     * Method untuk mendapatkan stok buku
     * @return jumlah stok buku yang tersedia
     */
    public int getStok() {
        return Stok;
    }

    /**
     * Method untuk mengatur stok buku
     * @param Stok jumlah stok baru untuk buku
     */
    public void setStok(int Stok) {
        this.Stok = Stok;
    }
    
    /**
     * Method untuk mengecek apakah buku masih tersedia untuk dipinjam
     * @return true jika stok > 0, false jika stok = 0
     */
    public boolean cekStok() {
        return Stok > 0;
    }
    
    /**
     * Method untuk mengurangi stok buku saat dipinjam
     * Stok akan berkurang 1 setiap kali dipanggil
     */
    public void decreaseDipinjam() {
        Stok--;
    }
    
    /**
     * Method untuk menambah stok buku saat dikembalikan
     * Stok akan bertambah 1 setiap kali dipanggil
     */
    public void increaseDipinjam() {
        Stok++;
    }
    
    /**
     * Method untuk menampilkan informasi lengkap buku dalam format yang rapi
     * @return String berisi informasi buku yang sudah diformat
     */
    public String printInfo() {
        return "ID Buku\t:" + ID + "\n" +
                "Judul\t:" + Judul + "\n" +
                "Penulis\t:" + Penulis + "\n" +
                "Tersedia\t:" + Stok + "\n";
    }
}