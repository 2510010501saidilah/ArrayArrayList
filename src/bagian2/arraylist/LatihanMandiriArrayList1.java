package bagian2.arraylist;

import java.util.ArrayList;

public class LatihanMandiriArrayList1 {
    public static void main(String[] args) {
        // 1. Membuat ArrayList<String> bernama daftarBelanja
        ArrayList<String> daftarBelanja = new ArrayList<>();

        // 2. Menambah 4 item ke dalam list
        daftarBelanja.add("Minyak Goreng");
        daftarBelanja.add("Beras");       // Ini adalah item ke-2 (indeks 1)
        daftarBelanja.add("Telur");
        daftarBelanja.add("Gula Pasir");

        System.out.println("Daftar awal sebelum dihapus: " + daftarBelanja);

        // 3. Hapus item ke-2
        // Ingat, dalam Java ArrayList indeks dimulai dari 0. Maka item ke-2 berada di indeks 1.
        daftarBelanja.remove(1); 

        System.out.println("\n--- Setelah Item Ke-2 Dihapus ---");

        // 4. Tampilkan isi list
        System.out.println("Isi daftar belanja saat ini:");
        for (int i = 0; i < daftarBelanja.size(); i++) {
            System.out.println((i + 1) + ". " + daftarBelanja.get(i));
        }

        // 5. Tampilkan jumlah akhir item
        System.out.println("\nJumlah akhir item: " + daftarBelanja.size());
    }
}
