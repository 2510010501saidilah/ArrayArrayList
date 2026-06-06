package tugas;
// Nama : Saidilah
// NPM : 2510010501
public class MainTugas {

    public static void main(String[] args) {

        KelasKuliah kelas = new KelasKuliah();

        // Array mata kuliah
        String[] mataKuliah = {
            "Pemrograman Java",
            "Basis Data",
            "Algoritma"
        };

        System.out.println("=== DAFTAR MATA KULIAH ===");
        for (String mk : mataKuliah) {
            System.out.println("- " + mk);
        }

        System.out.println();

        // Menambah minimal 5 mahasiswa
        kelas.tambahMahasiswa(new Mahasiswa("Saidilah", "231001", 85));
        kelas.tambahMahasiswa(new Mahasiswa("Fajar", "231002", 75));
        kelas.tambahMahasiswa(new Mahasiswa("Rasyid", "231003", 55));
        kelas.tambahMahasiswa(new Mahasiswa("Riza", "231004", 90));
        kelas.tambahMahasiswa(new Mahasiswa("Rifa'i", "231005", 50));

        // Menampilkan data mahasiswa
        kelas.tampilkanSemua();

        // Menampilkan rata-rata dan jumlah lulus
        System.out.println("Rata-rata Nilai : "
                + kelas.hitungRataRata());

        System.out.println("Jumlah Lulus : "
                + kelas.jumlahLulus());

        System.out.println("Jumlah Mahasiswa Awal : "
                + kelas.jumlahMahasiswa());

        // Menambah 1 mahasiswa baru
        kelas.tambahMahasiswa(
                new Mahasiswa("Ossama", "231006", 88));

        System.out.println();
        System.out.println("Mahasiswa baru berhasil ditambahkan.");

        System.out.println("Jumlah Mahasiswa Terbaru : "
                + kelas.jumlahMahasiswa());
    }
}
