package latihan2;
import java.util.Scanner;

public class PotonganPembelian {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Input
        System.out.print("Total pembelian Rp: ");
        double total = input.nextDouble();

        // Hitung potongan
        double potongan;
        if (total < 50000) {
            potongan = total * 0.05;
        } else {
            potongan = total * 0.20;
        }

        double bayar = total - potongan;

        // Output
        System.out.println("\n========== HASIL ===========");
        System.out.println("Besarnya potongan Rp. " + potongan);
        System.out.println("Jumlah yang harus dibayarkan Rp. " + bayar);
    }
}
