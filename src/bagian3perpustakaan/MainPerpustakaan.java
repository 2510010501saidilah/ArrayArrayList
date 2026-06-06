package bagian3perpustakaan;

public class MainPerpustakaan {
    public static void main(String[] args) {
        // Membuat objek pengelola
        Perpustakaan perpus = new Perpustakaan();
        
        // Membuat objek Buku lalu memasukkannya ke koleksi
        perpus.tambahBuku(new Buku("Paris Barantai", "Saidilah", 2017));
        perpus.tambahBuku(new Buku("Kota Seribu Sungai", "Utuh Banjar", 2018));
        perpus.tambahBuku(new Buku("Siring", "Mahaji Acan", 2019));
        
        perpus.tampilkanKoleksi();
        System.out.println();
        
        perpus.pinjamBuku("Kota Seribu Sungai");
        perpus.pinjamBuku("Kota Seribu Sungai"); // coba pinjam kedua kali
        System.out.println();
        // --- UJI COBA METHOD BARU: cariPenulis ---
        
        // Pengujian 1: Penulis yang ada di perpustakaan
        perpus.cariPenulis("Saidilah");
        System.out.println();
        
        // Pengujian 2: Penulis yang tidak ada di perpustakaan
        perpus.cariPenulis("Raditya Dika");
        
        System.out.println();
        perpus.tampilkanKoleksi();
        System.out.println("Buku tersedia: " + perpus.jumlahTersedia());
        
        // Proses Pengembalian (Uji Coba Method Baru)
        System.out.println("\n--- PROSES PENGEMBALIAN BUKU ---");
        perpus.kembalikanBuku("Kota Seribu Sungai"); // Mengembalikan buku yang sedang dipinjam
        perpus.kembalikanBuku("Paris Barantai"); // Mencoba mengembalikan buku yang belum dipinjam
        
        System.out.println("\n--- STATUS AKHIR ---");
        perpus.tampilkanKoleksi();
        System.out.println("Buku tersedia: " + perpus.jumlahTersedia());
    }
}
