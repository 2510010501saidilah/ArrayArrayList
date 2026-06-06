package tugas;

import java.util.ArrayList;

public class KelasKuliah {
    private ArrayList<Mahasiswa> daftarMahasiswa;

    public KelasKuliah() {
        daftarMahasiswa = new ArrayList<>();
    }

    public void tambahMahasiswa(Mahasiswa mhs) {
        daftarMahasiswa.add(mhs);
    }

    public double hitungRataRata() {
        double total = 0;

        for (Mahasiswa mhs : daftarMahasiswa) {
            total += mhs.getNilai();
        }

        return total / daftarMahasiswa.size();
    }

    public int jumlahLulus() {
        int jumlah = 0;

        for (Mahasiswa mhs : daftarMahasiswa) {
            if (mhs.lulus()) {
                jumlah++;
            }
        }

        return jumlah;
    }

    public void tampilkanSemua() {
        System.out.println("=== DAFTAR MAHASISWA ===");

        for (Mahasiswa mhs : daftarMahasiswa) {
            System.out.println("Nama  : " + mhs.getNama());
            System.out.println("NPM   : " + mhs.getNpm());
            System.out.println("Nilai : " + mhs.getNilai());
            System.out.println("Status: " +
                    (mhs.lulus() ? "Lulus" : "Tidak Lulus"));
            System.out.println("----------------------");
        }
    }

    public int jumlahMahasiswa() {
        return daftarMahasiswa.size();
    }
}
