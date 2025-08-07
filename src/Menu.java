import java.util.Scanner;

/**
 * Class Menu - Class untuk menangani semua tampilan menu dan input user
 * Class ini berisi method-method static untuk menampilkan menu dan menerima input
 * dari user untuk berbagai operasi dalam sistem perpustakaan
 */
public class Menu {

    // Scanner object untuk membaca input dari keyboard
    static Scanner sc = new Scanner(System.in);

    /**
     * Method untuk menampilkan menu utama aplikasi perpustakaan
     * @return pilihan menu yang dipilih user (0-3)
     */
    public static int menuUtama() {
        System.out.println("-------------------------------------");
        System.out.println("\tAplikasi Perpustakaan");
        System.out.println("-------------------------------------");
        System.out.println("\t\tMenu Utama");
        System.out.println("-------------------------------------");
        System.out.println("1. Keanggotaan");
        System.out.println("2. Manajemen Buku");
        System.out.println("3. Peminjaman Buku");
        System.out.println("0. Keluar");
        System.out.println("-------------------------------------");
        System.out.print("Masukkan Pilihan : ");
        return sc.nextInt();
    }

    /**
     * Method untuk menampilkan menu keanggotaan
     * @return pilihan menu keanggotaan yang dipilih user (0-3)
     */
    public static int menuKeanggotaan() {
        System.out.println("-------------------------------------");
        System.out.println("\t\tMenu Keanggotaan");
        System.out.println("-------------------------------------");
        System.out.println("1. Tambah Anggota");
        System.out.println("2. Hapus Anggota");
        System.out.println("3. Tampilkan Semua Anggota");
        System.out.println("0. Kembali Ke Menu Utama");
        System.out.println("-------------------------------------");
        System.out.print("Masukkan Pilihan : ");
        return sc.nextInt();
    }

    /**
     * Method untuk input data anggota baru
     * @return objek Anggota baru dengan data yang diinput user
     */
    public static Anggota tambahAnggota() {
        System.out.print("Masukkan Id : ");
        int id = sc.nextInt();
        sc.nextLine(); // Membersihkan buffer
        System.out.print("Masukkan Nama : ");
        String nama = sc.nextLine();
        System.out.print("Masukkan No Ktp : ");
        String ktp = sc.nextLine();
        System.out.print("Masukkan Alamat : ");
        String alamat = sc.nextLine();
        System.out.print("Masukkan Jenis Kelamin : ");
        String jeniskelamin = sc.nextLine();
        return new Anggota(id, nama, ktp, alamat, jeniskelamin);
    }

    /**
     * Method untuk input ID anggota yang akan dihapus
     * @return ID anggota yang akan dihapus
     */
    public static int hapusAnggota() {
        System.out.print("Masukkan id Anggota yang ingin dihapus : ");
        int id = sc.nextInt();
        return id;
    }

    /**
     * Method untuk konfirmasi penghapusan anggota
     * @param anggota objek Anggota yang akan dihapus
     * @return true jika user mengkonfirmasi penghapusan, false jika dibatalkan
     */
    public static boolean konfirmasiHapusAnggota(Anggota anggota) {
        System.out.println(anggota.printInfoAnggota());
        sc.nextLine(); // Membersihkan buffer
        System.out.print("Yakin ingin menghapus anggota ini (y / n) : ");
        String konfirmasi = sc.nextLine();
        return konfirmasi.equals("Y") || konfirmasi.equals("y");
    }

    /**
     * Method untuk menampilkan menu manajemen buku
     * @return pilihan menu buku yang dipilih user (0-4)
     */
    public static int menuBuku() {
        System.out.println("-------------------------------------");
        System.out.println("\t\tMenu Manajemen Buku");
        System.out.println("-------------------------------------");
        System.out.println("1. Tambah Buku");
        System.out.println("2. Edit Buku");
        System.out.println("3. Hapus Buku");
        System.out.println("4. Tampilkan Semua Buku");
        System.out.println("0. Kembali Ke Menu Utama");
        System.out.println("-------------------------------------");
        System.out.print("Masukkan Pilihan : ");
        return sc.nextInt();
    }

    /**
     * Method untuk input data buku baru
     * @return objek Buku baru dengan data yang diinput user
     */
    public static Buku tambahBuku() {
        System.out.print("Masukkan Id Buku : ");
        int idBuku = sc.nextInt();
        sc.nextLine(); // Membersihkan buffer
        System.out.print("Masukkan Judul Buku : ");
        String judulBuku = sc.nextLine();
        System.out.print("Masukkan Nama Penulis Buku : ");
        String penulisBuku = sc.nextLine();
        System.out.print("Masukkan Jumlah Stok Buku : ");
        int stokBuku = sc.nextInt();
        return new Buku(idBuku, penulisBuku, judulBuku, stokBuku);
    }

    /**
     * Method untuk input ID buku yang akan diedit
     * @return ID buku yang akan diedit
     */
    public static int editBuku() {
        System.out.print("Masukkan id Buku yang ingin diedit : ");
        int id = sc.nextInt();
        return id;
    }

    /**
     * Method untuk konfirmasi edit buku
     * @param buku objek Buku yang akan diedit
     * @return true jika user mengkonfirmasi edit, false jika dibatalkan
     */
    public static boolean konfirmasiEditBuku(Buku buku) {
        System.out.println(buku.printInfo());
        sc.nextLine(); // Membersihkan buffer
        System.out.print("Yakin ingin mengedit Buku ini (y / n) : ");
        String konfirmasi = sc.nextLine();
        return konfirmasi.equals("Y") || konfirmasi.equals("y");
    }

    /**
     * Method untuk input data buku yang akan diedit
     * @return objek Buku baru dengan data yang diinput user untuk edit
     */
    public static Buku inputEditBuku() {
        System.out.print("Masukkan Id baru : ");
        int idBuku = sc.nextInt();
        sc.nextLine(); // Membersihkan buffer
        System.out.print("Masukkan Judul baru : ");
        String judulBuku = sc.nextLine();
        System.out.print("Masukkan Nama Penulis baru : ");
        String penulisBuku = sc.nextLine();
        System.out.print("Masukkan Jumlah Stok baru : ");
        int stokBuku = sc.nextInt();
        return new Buku(idBuku, penulisBuku, judulBuku, stokBuku);
    }

    /**
     * Method untuk input ID buku yang akan dihapus
     * @return ID buku yang akan dihapus
     */
    public static int hapusBuku() {
        System.out.print("Masukkan id Buku yang ingin dihapus : ");
        int id = sc.nextInt();
        return id;
    }

    /**
     * Method untuk konfirmasi penghapusan buku
     * @param buku objek Buku yang akan dihapus
     * @return true jika user mengkonfirmasi penghapusan, false jika dibatalkan
     */
    public static boolean konfirmasiHapusBuku(Buku buku) {
        System.out.println(buku.printInfo());
        sc.nextLine(); // Membersihkan buffer
        System.out.print("Yakin ingin menghapus Buku ini (y / n) : ");
        String konfirmasi = sc.nextLine();
        return konfirmasi.equals("Y") || konfirmasi.equals("y");
    }

    /**
     * Method untuk menampilkan menu peminjaman buku
     * @return pilihan menu peminjaman yang dipilih user (0-3)
     */
    public static int menuPeminjaman() {
        System.out.println("-------------------------------------");
        System.out.println("\t\tMenu Peminjaman Buku");
        System.out.println("-------------------------------------");
        System.out.println("1. Pinjam Buku");
        System.out.println("2. Lihat Buku yang Dipinjam");
        System.out.println("3. Kembalikan Buku"); // Tambahan menu pengembalian
        System.out.println("0. Kembali Ke Menu Utama");
        System.out.println("-------------------------------------");
        System.out.print("Masukkan Pilihan : ");
        return sc.nextInt();
    }

    /**
     * Method untuk input ID buku yang akan dipinjam
     * @return ID buku yang akan dipinjam
     */
    public static int inputBukuId() {
        System.out.print("Masukkan Id Buku yang ingin dipinjam : ");
        int id = sc.nextInt();
        return id;
    }

    /**
     * Method untuk input ID peminjam buku
     * @return ID anggota yang akan meminjam buku
     */
    public static int inputPeminjamId() {
        System.out.print("Masukkan Id Peminjam : ");
        int id = sc.nextInt();
        return id;
    }

    /**
     * Method untuk input ID buku yang akan dikembalikan
     * @return ID buku yang akan dikembalikan
     */
    public static int inputBukuIdKembali() {
        System.out.print("Masukkan Id Buku yang ingin dikembalikan : ");
        int id = sc.nextInt();
        return id;
    }

    /**
     * Method untuk input ID peminjam yang mengembalikan buku
     * @return ID anggota yang mengembalikan buku
     */
    public static int inputPeminjamIdKembali() {
        System.out.print("Masukkan Id Peminjam yang mengembalikan : ");
        int id = sc.nextInt();
        return id;
    }
}
