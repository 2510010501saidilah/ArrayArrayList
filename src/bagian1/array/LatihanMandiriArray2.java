package bagian1.array;

public class LatihanMandiriArray2 {
    public static void main(String[] args) {
        String[] hari = {
            "Senin",
            "Selasa",
            "Rabu",
            "Kamis",
            "Minggu"
        };

        System.out.println("Hari dengan lebih dari 5 huruf:");

        for (String h : hari) {
            if (h.length() > 5) {
                System.out.println(h);
            }
        }
    }
}

