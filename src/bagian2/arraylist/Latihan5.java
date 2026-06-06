package bagian2.arraylist;

import java.util.ArrayList;

public class Latihan5 {
    public static void main(String[] args) {
        ArrayList<Integer> nilai = new ArrayList<>();
        nilai.add(80);
        nilai.add(75);
        nilai.add(90);

        int total = 0;
        for (int n : nilai) {      // for-each pada ArrayList
            total += n;
        }
        double rata = (double) total / nilai.size();

        System.out.println("Data      : " + nilai);
        System.out.println("Total     : " + total);
        // MENGGUNAKAN PRINTF UNTUK 2 ANGKA DI BELAKANG KOMA
        // \n digunakan untuk membuat baris baru
        System.out.printf("Rata-rata : %.2f\n", rata);
    }
}