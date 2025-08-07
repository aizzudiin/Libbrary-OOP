/**
 * Class Anggota - Subclass dari Person untuk menyimpan informasi anggota perpustakaan
 * Class ini mewarisi semua atribut dan method dari class Person
 * dan menambahkan fungsionalitas khusus untuk anggota perpustakaan
 */
public class Anggota extends Person {
    
    /**
     * Constructor untuk membuat objek Anggota baru
     * @param ID ID unik untuk anggota
     * @param Nama Nama lengkap anggota
     * @param KTP Nomor KTP anggota
     * @param Alamat Alamat anggota
     * @param JenisKelamin Jenis kelamin anggota
     */
    public Anggota(int ID, String Nama, String KTP, String Alamat, String JenisKelamin) {
        super(ID, Nama, KTP, Alamat, JenisKelamin);
    }
    
    /**
     * Method untuk menampilkan informasi lengkap anggota dalam format yang rapi
     * @return String berisi informasi anggota yang sudah diformat
     */
    public String printInfoAnggota() {
        return
                "ID\t:" + getId()+ "\n" +
                "Nama\t:" + getNama()+ "\n" +
                "No.KTP\t:" + getKtp()+ "\n" +
                "ALamat\t:" + getAlamat()+ "\n" +
                "Jenis Kelamin\t:" + getJenisKelamin();
    }    
}
