package latihan1;
import java.util.Scanner;

public class NilaiMahasiswa {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Input
        System.out.print("NPM : ");
        String npm = input.nextLine();

        System.out.print("Nama Mahasiswa : ");
        String nama = input.nextLine();

        System.out.print("Nilai Kehadiran : ");
        double absen = input.nextDouble();

        System.out.print("Nilai Tugas : ");
        double tugas = input.nextDouble();

        System.out.print("Nilai UTS : ");
        double uts = input.nextDouble();

        System.out.print("Nilai UAS : ");
        double uas = input.nextDouble();

        // Hitung nilai akhir
        double nilaiAkhir = (0.1 * absen) + (0.2 * tugas) + (0.3 * uts) + (0.4 * uas);
        String grade, keterangan;

        if (nilaiAkhir <= 45) {
            grade = "E"; keterangan = "KURANG SEKALI";
        } else if (nilaiAkhir <= 55) {
            grade = "D"; keterangan = "KURANG";
        } else if (nilaiAkhir <= 65) {
            grade = "C"; keterangan = "CUKUP";
        } else if (nilaiAkhir <= 75) {
            grade = "B"; keterangan = "BAIK";
        } else {
            grade = "A"; keterangan = "ISTIMEWA";
        }

        // Output
        System.out.println("\n========== HASIL ===========");
        System.out.println("NPM               : " + npm);
        System.out.println("Nama Mahasiswa    : " + nama);
        System.out.println("Nilai Rata-rata   : " + nilaiAkhir);
        System.out.println("Grade             : " + grade);
        System.out.println("Keterangan        : " + keterangan);
    }
}

