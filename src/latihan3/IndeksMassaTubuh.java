package latihan3;
import java.util.Scanner;

public class IndeksMassaTubuh {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Input
        System.out.print("Masukkan Berat Badan (Kilogram): ");
        double berat = input.nextDouble();

        System.out.print("Masukkan Tinggi Badan (Meter): ");
        double tinggi = input.nextDouble();

        // Hitung IMT
        double imt = berat / (tinggi * tinggi);
        String kategori;

        if (imt <= 18.4) {
            kategori = "Berat Badan Kurang";
        } else if (imt <= 24.9) {
            kategori = "Berat Badan Ideal";
        } else if (imt <= 29.9) {
            kategori = "Berat Badan Lebih";
        } else if (imt <= 39.9) {
            kategori = "Gemuk";
        } else {
            kategori = "Sangat Gemuk";
        }

        // Output
        System.out.println("\n========== HASIL ===========");
        System.out.println("Nilai IMT : " + imt);
        System.out.println("Kriteria  : " + kategori);
    }
}
