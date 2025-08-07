# Aplikasi Perpustakaan

## Deskripsi Project
Aplikasi perpustakaan sederhana yang dibangun menggunakan Java dengan konsep Object-Oriented Programming (OOP). Aplikasi ini memungkinkan pengguna untuk mengelola anggota perpustakaan, buku, dan sistem peminjaman buku.

## Struktur Project

### 1. Class `Person` (Superclass)
**File**: `src/Person.java`

Class dasar yang menyimpan informasi umum tentang seseorang. Class ini akan diwarisi oleh class `Anggota`.

**Atribut**:
- `id` (int): ID unik setiap person
- `nama` (String): Nama lengkap person
- `ktp` (String): Nomor KTP person
- `alamat` (String): Alamat person
- `jenisKelamin` (String): Jenis kelamin person

**Method**:
- Constructor dengan parameter lengkap
- Getter dan setter untuk semua atribut

### 2. Class `Anggota` (Subclass dari Person)
**File**: `src/Anggota.java`

Class yang mewarisi `Person` dan menambahkan fungsionalitas khusus untuk anggota perpustakaan.

**Method**:
- Constructor yang memanggil super constructor
- `printInfoAnggota()`: Menampilkan informasi lengkap anggota dalam format yang rapi

### 3. Class `Buku`
**File**: `src/Buku.java`

Class untuk menyimpan informasi buku dan mengelola stok buku.

**Atribut**:
- `ID` (int): ID unik buku
- `Penulis` (String): Nama penulis buku
- `Judul` (String): Judul buku
- `Stok` (int): Jumlah stok buku yang tersedia

**Method**:
- Constructor dengan parameter lengkap
- Getter dan setter untuk semua atribut
- `cekStok()`: Mengecek apakah buku masih tersedia (stok > 0)
- `decreaseDipinjam()`: Mengurangi stok saat dipinjam
- `increaseDipinjam()`: Menambah stok saat dikembalikan
- `printInfo()`: Menampilkan informasi lengkap buku

### 4. Class `BukuDipinjam` (Subclass dari Buku)
**File**: `src/BukuDipinjam.java`

Class yang mewarisi `Buku` dan menambahkan daftar peminjam untuk tracking siapa saja yang meminjam buku tersebut.

**Atribut**:
- `peminjam` (ArrayList<Anggota>): Daftar anggota yang meminjam buku

**Method**:
- Constructor yang memanggil super constructor dan menginisialisasi ArrayList peminjam
- Getter dan setter untuk daftar peminjam
- `printInfo()`: Override method untuk menampilkan buku beserta daftar peminjamnya

### 5. Class `Menu`
**File**: `src/Menu.java`

Class untuk menangani semua tampilan menu dan input user. Berisi method-method static untuk menampilkan menu dan menerima input.

**Method Menu Utama**:
- `menuUtama()`: Menu utama aplikasi (0-3)
- `menuKeanggotaan()`: Menu manajemen anggota (0-3)
- `menuBuku()`: Menu manajemen buku (0-4)
- `menuPeminjaman()`: Menu peminjaman buku (0-3)

**Method Input Anggota**:
- `tambahAnggota()`: Input data anggota baru
- `hapusAnggota()`: Input ID anggota yang akan dihapus
- `konfirmasiHapusAnggota()`: Konfirmasi penghapusan anggota

**Method Input Buku**:
- `tambahBuku()`: Input data buku baru
- `editBuku()`: Input ID buku yang akan diedit
- `konfirmasiEditBuku()`: Konfirmasi edit buku
- `inputEditBuku()`: Input data buku yang akan diedit
- `hapusBuku()`: Input ID buku yang akan dihapus
- `konfirmasiHapusBuku()`: Konfirmasi penghapusan buku

**Method Input Peminjaman**:
- `inputBukuId()`: Input ID buku yang akan dipinjam
- `inputPeminjamId()`: Input ID peminjam buku
- `inputBukuIdKembali()`: Input ID buku yang akan dikembalikan
- `inputPeminjamIdKembali()`: Input ID peminjam yang mengembalikan

### 6. Class `main`
**File**: `src/main.java`

Class utama yang menjalankan aplikasi perpustakaan. Berisi method main yang mengatur alur program utama dan mengelola semua operasi CRUD.

**Variable Utama**:
- `memberTerdaftar` (ArrayList<Anggota>): Menyimpan semua anggota yang terdaftar
- `bukuTerdaftar` (ArrayList<Buku>): Menyimpan semua buku yang terdaftar
- `bukuDipinjam` (ArrayList<BukuDipinjam>): Menyimpan buku yang sedang dipinjam

**Alur Program**:
1. **Inisialisasi**: Membuat ArrayList untuk menyimpan data
2. **Loop Utama**: Program berjalan dalam infinite loop sampai user memilih keluar
3. **Menu Utama**: Menampilkan 3 menu utama (Keanggotaan, Manajemen Buku, Peminjaman)
4. **Sub-menu**: Setiap menu utama memiliki sub-menu dengan operasi CRUD

## Fitur Aplikasi

### 1. Manajemen Keanggotaan
- **Tambah Anggota**: Menambahkan anggota baru dengan data lengkap
- **Hapus Anggota**: Menghapus anggota berdasarkan ID dengan konfirmasi
- **Tampilkan Anggota**: Menampilkan semua anggota yang terdaftar

### 2. Manajemen Buku
- **Tambah Buku**: Menambahkan buku baru dengan stok
- **Edit Buku**: Mengubah data buku yang sudah ada
- **Hapus Buku**: Menghapus buku berdasarkan ID dengan konfirmasi
- **Tampilkan Buku**: Menampilkan semua buku dengan stok tersedia

### 3. Sistem Peminjaman
- **Pinjam Buku**: Meminjam buku dengan validasi stok dan anggota
- **Lihat Peminjaman**: Menampilkan buku yang sedang dipinjam beserta peminjamnya
- **Kembalikan Buku**: Mengembalikan buku dan menambah stok

## Cara Menjalankan

1. **Compile semua file Java**:
   ```bash
   javac src/*.java
   ```

2. **Jalankan aplikasi**:
   ```bash
   java -cp src main
   ```

## Konsep OOP yang Diterapkan

1. **Inheritance**: 
   - `Person` → `Anggota`
   - `Buku` → `BukuDipinjam`

2. **Encapsulation**: 
   - Semua atribut private dengan getter/setter

3. **Polymorphism**: 
   - Override method `printInfo()` di class `BukuDipinjam`

4. **Abstraction**: 
   - Class `Menu` mengabstraksi semua input/output user

## Struktur Data

- **ArrayList**: Digunakan untuk menyimpan data dinamis
- **Scanner**: Untuk membaca input dari keyboard
- **String**: Untuk menyimpan data teks
- **int**: Untuk menyimpan ID dan stok

## Validasi Data

- Pengecekan keberadaan ID sebelum operasi
- Validasi stok buku sebelum peminjaman
- Konfirmasi sebelum penghapusan data
- Pengecekan daftar kosong sebelum menampilkan data
