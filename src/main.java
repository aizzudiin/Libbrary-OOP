import java.util.ArrayList;
import java.util.Scanner;

/**
 * Class main - Class utama yang menjalankan aplikasi perpustakaan
 * Class ini berisi method main yang mengatur alur program utama
 * dan mengelola semua operasi CRUD untuk anggota, buku, dan peminjaman
 */
public class main {

    // Scanner object untuk membaca input dari keyboard
    static Scanner sc = new Scanner(System.in);

    /**
     * Method main - Entry point aplikasi perpustakaan
     * Method ini menjalankan loop utama program dan mengatur semua operasi
     * @param args parameter command line (tidak digunakan)
     */
    public static void main(String [] args) {

        // ArrayList untuk menyimpan semua anggota yang terdaftar
        ArrayList<Anggota> memberTerdaftar = new ArrayList<Anggota>();
        // ArrayList untuk menyimpan semua buku yang terdaftar
        ArrayList<Buku> bukuTerdaftar = new ArrayList<Buku>();
        // ArrayList untuk menyimpan buku yang sedang dipinjam
        ArrayList<BukuDipinjam> bukuDipinjam = new ArrayList<BukuDipinjam>();

        // Variable untuk menyimpan pilihan menu user
        int pilihan;

        // Loop utama program yang berjalan terus sampai user memilih keluar
        for (int i = 0; i >= 0; i++) {
            // Menampilkan menu utama dan mendapatkan pilihan user
            pilihan = Menu.menuUtama();

            // Jika user memilih 0, keluar dari aplikasi
            if (pilihan == 0) {
                System.exit(0);
            } 
            // Menu 1: Keanggotaan
            else if (pilihan == 1) {
                // Menampilkan sub-menu keanggotaan
                pilihan = Menu.menuKeanggotaan();
                
                // Jika user memilih 0, kembali ke menu utama
                if (pilihan == 0) {
                    continue;
                } 
                // Sub-menu 1: Tambah Anggota
                else if (pilihan == 1) {
                    // Menambahkan anggota baru ke daftar
                    memberTerdaftar.add(Menu.tambahAnggota());
                    System.out.println("-----------------------------------");
                    System.out.println("Anggota Berhasil Ditambahkan!\n");
                    continue;
                } 
                // Sub-menu 2: Hapus Anggota
                else if (pilihan == 2) {
                    // Mendapatkan ID anggota yang akan dihapus
                    int selectedId = Menu.hapusAnggota();
                    // Variable untuk menandai apakah ID ditemukan
                    boolean adaId = false;
                    // Variable untuk menyimpan index anggota dalam ArrayList
                    int index = 0;
                    
                    // Mencari anggota berdasarkan ID
                    for (int j = 0; j < memberTerdaftar.size(); j++) {
                        if (memberTerdaftar.get(j).getId() == selectedId) {
                            adaId = true;
                            index = j;
                        }
                    }
                    
                    // Jika ID ditemukan
                    if (adaId) {
                        // Konfirmasi penghapusan
                        boolean konfirmasi = Menu.konfirmasiHapusAnggota(memberTerdaftar.get(index));
                        if (konfirmasi) {
                            // Menghapus anggota dari daftar
                            memberTerdaftar.remove(index);
                            System.out.println("Anggota Berhasil Dihapus");
                            sc.nextLine();
                        } else {
                            System.out.println("Membatalkan");
                            sc.nextLine();
                        }
                    } else {
                        System.out.println("Id Tidak Ditemukan");
                        sc.nextLine();
                    }
                } 
                // Sub-menu 3: Tampilkan Semua Anggota
                else if (pilihan == 3) {
                    // Mengecek apakah ada anggota yang terdaftar
                    if (!memberTerdaftar.isEmpty()) {
                        // Menampilkan semua anggota
                        for (int j = 0; j < memberTerdaftar.size(); j++) {
                            System.out.println(memberTerdaftar.get(j).printInfoAnggota());
                            sc.nextLine();
                        }
                    } else {
                        System.out.println("Belum ada anggota yang dapat ditampilkan");
                        sc.nextLine();
                    }
                }
            } 
            // Menu 2: Manajemen Buku
            else if (pilihan == 2) {
                // Menampilkan sub-menu manajemen buku
                pilihan = Menu.menuBuku();

                // Jika user memilih 0, kembali ke menu utama
                if (pilihan == 0) {
                    continue;
                } 
                // Sub-menu 1: Tambah Buku
                else if (pilihan == 1) {
                    // Menambahkan buku baru ke daftar
                    bukuTerdaftar.add(Menu.tambahBuku());
                    System.out.println("-----------------------------------");
                    System.out.println("Buku Berhasil Ditambahkan!\n");
                    continue;
                } 
                // Sub-menu 2: Edit Buku
                else if (pilihan == 2) {
                    // Mendapatkan ID buku yang akan diedit
                    int selectedId = Menu.editBuku();

                    // Variable untuk menandai apakah ID ditemukan
                    boolean adaId = false;
                    // Variable untuk menyimpan index buku dalam ArrayList
                    int index = 0;
                    
                    // Mencari buku berdasarkan ID
                    for (int j = 0; j < bukuTerdaftar.size(); j++) {
                        if (bukuTerdaftar.get(j).getID() == selectedId) {
                            adaId = true;
                            index = j;
                        }
                    }
                    
                    // Jika ID ditemukan
                    if (adaId) {
                        // Konfirmasi edit
                        boolean konfirmasi = Menu.konfirmasiEditBuku(bukuTerdaftar.get(index));
                        if (konfirmasi) {
                            // Mendapatkan data buku baru dari user
                            Buku book = Menu.inputEditBuku();
                            // Mengupdate data buku
                            bukuTerdaftar.get(index).setID(book.getID());
                            bukuTerdaftar.get(index).setPenulis(book.getPenulis());
                            bukuTerdaftar.get(index).setJudul(book.getJudul());
                            bukuTerdaftar.get(index).setStok(book.getStok());
                            System.out.println("Buku Berhasil Di Edit");
                            sc.nextLine();
                        } else {
                            System.out.println("Membatalkan");
                        }
                    } else {
                        System.out.println("Id Buku tidak ditemukan");
                        sc.nextLine();
                    }
                } 
                // Sub-menu 3: Hapus Buku
                else if (pilihan == 3) {
                    // Mendapatkan ID buku yang akan dihapus
                    int selectedId = Menu.hapusBuku();
                    // Variable untuk menandai apakah ID ditemukan
                    boolean adaId = false;
                    // Variable untuk menyimpan index buku dalam ArrayList
                    int index = 0;
                    
                    // Mencari buku berdasarkan ID
                    for (int j = 0; j < bukuTerdaftar.size(); j++) {
                        if (bukuTerdaftar.get(j).getID() == selectedId) {
                            adaId = true;
                            index = j;
                        }
                    }
                    
                    // Jika ID ditemukan
                    if (adaId) {
                        // Konfirmasi penghapusan
                        boolean konfirmasi = Menu.konfirmasiHapusBuku(bukuTerdaftar.get(index));
                        if (konfirmasi) {
                            // Menghapus buku dari daftar
                            bukuTerdaftar.remove(index);
                            System.out.println("Buku Berhasil Dihapus");
                            sc.nextLine();
                        } else {
                            System.out.println("Membatalkan");
                            sc.nextLine();
                        }
                    } else {
                        System.out.println("Id Tidak Ditemukan");
                        sc.nextLine();
                    }
                } 
                // Sub-menu 4: Tampilkan Semua Buku
                else if (pilihan == 4) {
                    // Mengecek apakah ada buku yang terdaftar
                    if (!bukuTerdaftar.isEmpty()) {
                        // Menampilkan semua buku
                        for (int j = 0; j < bukuTerdaftar.size(); j++) {
                            System.out.println(bukuTerdaftar.get(j).printInfo());
                            sc.nextLine();
                        }
                    } else {
                        System.out.println("Belum ada Buku yang dapat ditampilkan");
                        sc.nextLine();
                    }
                }
            } 
            // Menu 3: Peminjaman Buku
            else if (pilihan == 3) {
                // Menampilkan sub-menu peminjaman buku
                pilihan = Menu.menuPeminjaman();

                // Jika user memilih 0, kembali ke menu utama
                if (pilihan == 0) {
                    continue;
                } 
                // Sub-menu 1: Pinjam Buku
                else if (pilihan == 1) {
                    // Mendapatkan ID buku dan ID peminjam
                    int idBukuPinjam = Menu.inputBukuId();
                    int idPeminjamBuku = Menu.inputPeminjamId();
                    // Variable untuk menandai apakah ID buku ditemukan
                    boolean adaIdBuku = false;
                    // Variable untuk menandai apakah ID peminjam ditemukan
                    boolean adaIdPeminjam = false;
                    // Variable untuk menyimpan index buku dalam ArrayList
                    int bukuIndex = 0;
                    // Variable untuk menyimpan index peminjam dalam ArrayList
                    int peminjamIndex = 0;

                    // Mencari buku berdasarkan ID
                    for (int j = 0; j < bukuTerdaftar.size(); j++) {
                        if (bukuTerdaftar.get(j).getID() == idBukuPinjam) {
                            adaIdBuku = true;
                            bukuIndex = j;
                        }
                    }

                    // Mencari anggota berdasarkan ID
                    for (int j = 0; j < memberTerdaftar.size(); j++) {
                        if (memberTerdaftar.get(j).getId() == idPeminjamBuku) {
                            adaIdPeminjam = true;
                            peminjamIndex = j;
                        }
                    }

                    // Jika buku dan peminjam ditemukan
                    if (adaIdBuku && adaIdPeminjam) {
                        // Mendapatkan objek buku dan peminjam
                        Buku buku = bukuTerdaftar.get(bukuIndex);
                        Anggota memberPinjam = memberTerdaftar.get(peminjamIndex);
                        
                        // Mengecek apakah stok buku tersedia
                        if (buku.cekStok()) {
                            // Variable untuk menandai apakah buku sudah ada di daftar dipinjam
                            boolean bukuSudahDipinjam = false;
                            
                            // Mencari apakah buku sudah ada di daftar dipinjam
                            for (BukuDipinjam bd : bukuDipinjam) {
                                if (bd.getID() == buku.getID()) {
                                    // Menambahkan peminjam ke daftar peminjam buku yang sudah ada
                                    bd.getPeminjam().add(memberTerdaftar.get(peminjamIndex));
                                    bukuSudahDipinjam = true;
                                    break;
                                }
                            }

                            // Jika buku belum ada di daftar dipinjam
                            if (!bukuSudahDipinjam) {
                                // Membuat objek BukuDipinjam baru
                                BukuDipinjam bukuDipinjamBaru = new BukuDipinjam(buku.getID(), buku.getPenulis(),
                                        buku.getJudul(), buku.getStok());
                                // Menambahkan peminjam ke daftar
                                bukuDipinjamBaru.getPeminjam().add(memberTerdaftar.get(peminjamIndex));
                                // Menambahkan ke daftar buku dipinjam
                                bukuDipinjam.add(bukuDipinjamBaru);
                            }

                            // Mengurangi stok buku
                            buku.decreaseDipinjam();
                            System.out.println(
                                    "buku " + buku.getJudul() + " Berhasil Dipinjam oleh: " + memberPinjam.getNama());
                            sc.nextLine();
                        } else {
                            System.out.println("Buku tidak tersedia atau Stok Habis");
                            sc.nextLine();
                        }
                    } else {
                        // Jika buku atau peminjam tidak ditemukan
                        System.out.println("Buku atau ID Anggota tidak ditemukan");
                        sc.nextLine();
                    }
                } 
                // Sub-menu 2: Lihat Buku yang Dipinjam
                else if (pilihan == 2) {
                    // Mengecek apakah ada buku yang dipinjam
                    if (!bukuDipinjam.isEmpty()) {
                        // Menampilkan semua buku yang dipinjam
                        for (BukuDipinjam bd : bukuDipinjam) {
                            System.out.println(bd.printInfo());
                        }
                        sc.nextLine();
                    } else {
                        System.out.println("Belum ada buku yang dipinjam.");
                        sc.nextLine();
                    }
                } 
                // Sub-menu 3: Pengembalian Buku
                else if (pilihan == 3) {
                    // Mendapatkan ID buku dan ID peminjam yang mengembalikan
                    int idBukuKembali = Menu.inputBukuIdKembali();
                    int idPeminjamKembali = Menu.inputPeminjamIdKembali();
                    // Variable untuk menandai apakah buku ditemukan di daftar dipinjam
                    boolean adaBukuDipinjam = false;
                    // Variable untuk menyimpan index buku dalam ArrayList bukuDipinjam
                    int indexBukuDipinjam = -1;
                    
                    // Mencari buku di daftar buku dipinjam
                    for (int j = 0; j < bukuDipinjam.size(); j++) {
                        if (bukuDipinjam.get(j).getID() == idBukuKembali) {
                            adaBukuDipinjam = true;
                            indexBukuDipinjam = j;
                            break;
                        }
                    }
                    
                    // Jika buku ditemukan di daftar dipinjam
                    if (adaBukuDipinjam) {
                        // Mendapatkan objek buku yang dikembalikan
                        BukuDipinjam bukuDikembalikan = bukuDipinjam.get(indexBukuDipinjam);
                        // Mendapatkan daftar peminjam buku tersebut
                        ArrayList<Anggota> peminjamList = bukuDikembalikan.getPeminjam();
                        // Variable untuk menyimpan index peminjam dalam daftar peminjam
                        int indexPeminjam = -1;
                        
                        // Mencari peminjam dalam daftar peminjam buku
                        for (int k = 0; k < peminjamList.size(); k++) {
                            if (peminjamList.get(k).getId() == idPeminjamKembali) {
                                indexPeminjam = k;
                                break;
                            }
                        }
                        
                        // Jika peminjam ditemukan
                        if (indexPeminjam != -1) {
                            // Menghapus peminjam dari daftar peminjam buku
                            peminjamList.remove(indexPeminjam);
                            
                            // Menambah stok buku di daftar buku utama
                            for (Buku buku : bukuTerdaftar) {
                                if (buku.getID() == idBukuKembali) {
                                    buku.increaseDipinjam();
                                    break;
                                }
                            }
                            
                            // Jika tidak ada peminjam lagi, hapus dari daftar bukuDipinjam
                            if (peminjamList.isEmpty()) {
                                bukuDipinjam.remove(indexBukuDipinjam);
                            }
                            System.out.println("Buku berhasil dikembalikan!");
                            sc.nextLine();
                        } else {
                            System.out.println("ID peminjam tidak ditemukan pada buku ini.");
                            sc.nextLine();
                        }
                    } else {
                        System.out.println("ID buku tidak ditemukan pada daftar buku dipinjam.");
                        sc.nextLine();
                    }
                }
            }
        }
    }
}