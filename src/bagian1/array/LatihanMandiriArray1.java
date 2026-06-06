package bagian1.array;

public class LatihanMandiriArray1 {
    public static void main(String[] args) {
        double[] suhu = {29.5, 31.2, 28.7, 33.1, 30.4, 27.9};

        double tertinggi = suhu[0];
        double terendah = suhu[0];

        for (int i = 1; i < suhu.length; i++) {
            if (suhu[i] > tertinggi) {
                tertinggi = suhu[i];
            }

            if (suhu[i] < terendah) {
                terendah = suhu[i];
            }
        }

        System.out.println("Suhu tertinggi: " + tertinggi);
        System.out.println("Suhu terendah: " + terendah);
    }
} 
