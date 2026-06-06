package bagian3perpustakaan;

import java.util.ArrayList;

public class Perpustakaan {
    // ArrayList yang menampung objek bertipe Buku
    private ArrayList<Buku> koleksi = new ArrayList<>();

    // Menambah satu buku ke koleksi
    public void tambahBuku(Buku buku) {
        koleksi.add(buku);
    }

    // Menampilkan seluruh koleksi beserta nomor urut
    public void tampilkanKoleksi() {
        System.out.println("== Koleksi Perpustakaan ==");
        for (int i = 0; i < koleksi.size(); i++) {
            Buku b = koleksi.get(i);
            System.out.println((i + 1) + ". " + b.info());
        }
    }

    // Mencari buku berdasarkan judul, lalu menandainya dipinjam
    public void pinjamBuku(String judul) {
        for (Buku b : koleksi) {
            if (b.getJudul().equals(judul)) {
                if (b.isDipinjam()) {
                    System.out.println(judul + " sedang dipinjam.");
                } else {
                    b.setDipinjam(true);
                    System.out.println(judul + " berhasil dipinjam.");
                }
                return;
            }
        }
        System.out.println("Buku " + judul + " tidak ditemukan.");
    }
    
    // =========================================================================
    // METHOD BARU: Mengubah status buku menjadi tidak dipinjam (tersedia lagi)
    // =========================================================================
    public void kembalikanBuku(String judul) {
        for (Buku b : koleksi) {
            // Mencari buku yang judulnya cocok
            if (b.getJudul().equals(judul)) {
                if (b.isDipinjam()) {
                    b.setDipinjam(false); // Ubah status menjadi tidak dipinjam
                    System.out.println("Buku " + judul + " berhasil dikembalikan.");
                } else {
                    System.out.println("Buku " + judul + " memang belum dipinjam.");
                }
                return; // Keluar dari method jika buku sudah ditemukan
            }
        }
        System.out.println("Buku " + judul + " tidak ditemukan di perpustakaan.");
    }

    // =========================================================================
    // METHOD BARU: Mencari dan menampilkan semua buku berdasarkan nama penulis
    // =========================================================================
    public void cariPenulis(String penulis) {
        System.out.println("== Hasil Pencarian Buku Karya: " + penulis + " ==");
        boolean ditemukan = false;
        int nomor = 1;

        for (Buku b : koleksi) {
            // Menggunakan equalsIgnoreCase agar pencarian tidak sensitif huruf kapital/kecil
            if (b.getPenulis().equalsIgnoreCase(penulis)) {
                System.out.println(nomor + ". " + b.info());
                nomor++;
                ditemukan = true; // Menandai bahwa minimal ada 1 buku ditemukan
            }
        }

        // Jika setelah keliling list tidak ada penulis yang cocok
        if (!ditemukan) {
            System.out.println("Tidak ada buku yang ditemukan dari penulis tersebut.");
        }
    }
    
    // Menghitung jumlah buku yang masih tersedia
    public int jumlahTersedia() {
        int jumlah = 0;
        for (Buku b : koleksi) {
            if (!b.isDipinjam()) {
                jumlah++;
            }
        }
        return jumlah;
    }
}
