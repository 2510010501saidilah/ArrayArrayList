package bagian3perpustakaan;

public class Buku {
    // Atribut: data yang dimiliki setiap buku
    private String judul;
    private String penulis;
    private boolean dipinjam;
    private int tahunTerbit; // <-- 1. Tambah atribut baru di sini
    
    // Constructor: dipanggil saat objek dibuat
    // Constructor: diperbarui untuk menerima parameter int tahunTerbit    
    public Buku(String judul, String penulis, int tahunTerbit) {
        this.judul = judul;
        this.penulis = penulis;
        this.dipinjam = false; // buku baru dianggap tersedia
        this.tahunTerbit = tahunTerbit; // <-- 2. Inisialisasi atribut baru
        this.dipinjam = false; // buku baru dianggap tersedia
    }
    
    // Getter: cara membaca atribut dari luar class
    public String getJudul() {
    return judul;
    }

    public String getPenulis() {
        return penulis;
    }

    public boolean isDipinjam() {
        return dipinjam;
    }

    // Method untuk mengubah status pinjam
    public void setDipinjam(boolean dipinjam) {
        this.dipinjam = dipinjam;
    }

    // <-- 3. Tambah Getter baru untuk tahunTerbit
    public int getTahunTerbit() {
        return tahunTerbit;
    }
    
    // Mengembalikan keterangan buku dalam bentuk teks
    // <-- 4. Perbarui method info() untuk menampilkan tahun terbit
    public String info() {
        String status = dipinjam ? "Dipinjam" : "Tersedia";
        return judul + " (" + tahunTerbit + ") oleh " + penulis + " [" + status + "]";
    }
}    