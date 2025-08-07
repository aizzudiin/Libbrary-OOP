/**
 * Class Person - Superclass untuk menyimpan informasi dasar seseorang
 * Class ini berisi atribut-atribut umum yang dimiliki oleh setiap orang
 * dan akan diwarisi oleh class Anggota
 */
public class Person {
    // Atribut untuk menyimpan ID unik setiap person
    private int id;
    // Atribut untuk menyimpan nama lengkap person
    private String nama;
    // Atribut untuk menyimpan nomor KTP person
    private String ktp;
    // Atribut untuk menyimpan alamat person
    private String alamat;
    // Atribut untuk menyimpan jenis kelamin person
    private String jenisKelamin;

    /**
     * Constructor untuk membuat objek Person baru
     * @param id ID unik untuk person
     * @param nama Nama lengkap person
     * @param ktp Nomor KTP person
     * @param alamat Alamat person
     * @param jenisKelamin Jenis kelamin person
     */
    public Person(int id, String nama, String ktp, String alamat, String jenisKelamin) {
        this.id = id;
        this.nama = nama;
        this.ktp = ktp;
        this.alamat = alamat;
        this.jenisKelamin = jenisKelamin;
    }

    /**
     * Method untuk mendapatkan ID person
     * @return ID person
     */
    public int getId() {
        return id;
    }

    /**
     * Method untuk mengatur ID person
     * @param id ID baru untuk person
     */
    public void setId(int id) {
        this.id = id;
    }

    /**
     * Method untuk mendapatkan nama person
     * @return nama person
     */
    public String getNama() {
        return nama;
    }

    /**
     * Method untuk mengatur nama person
     * @param nama nama baru untuk person
     */
    public void setNama(String nama) {
        this.nama = nama;
    }

    /**
     * Method untuk mendapatkan nomor KTP person
     * @return nomor KTP person
     */
    public String getKtp() {
        return ktp;
    }

    /**
     * Method untuk mengatur nomor KTP person
     * @param ktp nomor KTP baru untuk person
     */
    public void setKtp(String ktp) {
        this.ktp = ktp;
    }

    /**
     * Method untuk mendapatkan alamat person
     * @return alamat person
     */
    public String getAlamat() {
        return alamat;
    }

    /**
     * Method untuk mengatur alamat person
     * @param alamat alamat baru untuk person
     */
    public void setAlamat(String alamat) {
        this.alamat = alamat;
    }

    /**
     * Method untuk mendapatkan jenis kelamin person
     * @return jenis kelamin person
     */
    public String getJenisKelamin() {
        return jenisKelamin;
    }

    /**
     * Method untuk mengatur jenis kelamin person
     * @param jenisKelamin jenis kelamin baru untuk person
     */
    public void setJenisKelamin(String jenisKelamin) {
        this.jenisKelamin = jenisKelamin;
    }

}