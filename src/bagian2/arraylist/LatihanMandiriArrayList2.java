package bagian2.arraylist;

import java.util.ArrayList;

public class LatihanMandiriArrayList2 {
    public static void main(String[] args) {
        // 1. Membuat ArrayList<Integer>
        ArrayList<Integer> daftarAngka = new ArrayList<>();

        // 2. Mengisi ArrayList dengan 5 angka
        daftarAngka.add(23);
        daftarAngka.add(87);
        daftarAngka.add(12);
        daftarAngka.add(65);
        daftarAngka.add(45);

        // Menampilkan seluruh isi list terlebih dahulu
        System.out.println("Isi daftar angka: " + daftarAngka);

        // 3. Menelusuri elemen untuk mencari nilai terbesar
        // Kita asumsikan angka pertama (indeks 0) sebagai yang terbesar sementara
        int angkaTerbesar = daftarAngka.get(0);

        // Lakukan perulangan (loop) untuk memeriksa setiap elemen
        for (int i = 1; i < daftarAngka.size(); i++) {
            // Jika ditemukan angka yang lebih besar dari variabel angkaTerbesar
            if (daftarAngka.get(i) > angkaTerbesar) {
                // Update nilai angkaTerbesar dengan angka yang baru ditemukan
                angkaTerbesar = daftarAngka.get(i);
            }
        }

        // 4. Tampilkan nilai terbesar
        System.out.println("---------------------------------");
        System.out.println("Nilai terbesar di dalam list adalah: " + angkaTerbesar);
    }
}