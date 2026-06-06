package bagian2.arraylist;

import java.util.ArrayList;

public class LatihanMandiriArrayList3 {
    public static void main(String[] args) {
        // 1. Membuat ArrayList<String> bernama daftarNama
        ArrayList<String> daftarNama = new ArrayList<>();

        // 2. Menambah 6 nama ke dalam list
        daftarNama.add("Saidilah");
        daftarNama.add("Fajar");
        daftarNama.add("Riza");
        daftarNama.add("Ossama");
        daftarNama.add("Rifa'i");
        daftarNama.add("Rasyid");

        System.out.println("Semua nama di dalam list: " + daftarNama);
        System.out.println("----------------------------------------");
        System.out.println("Nama yang diawali dengan huruf 'A':");

        // 3. Menelusuri seluruh elemen menggunakan for-each loop
        for (String nama : daftarNama) {
            // 4. Memeriksa apakah nama diawali dengan huruf "A"
            if (nama.startsWith("A")) {
                // Cetak nama yang memenuhi syarat
                System.out.println("- " + nama);
            }
        }
    }
}

