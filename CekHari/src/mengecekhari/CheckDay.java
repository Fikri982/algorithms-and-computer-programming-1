package mengecekhari;
import java.util.Scanner;

public class CheckDay {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Masukkan nilai hari (0-6): ");
        int day = input.nextInt();
        if (day == 0) {
            System.out.println("Minggu");
        } else if (day == 1) {
            System.out.println("Senin");
        } else if (day == 2) {
            System.out.println("Selasa");
        } else if (day == 3) {
            System.out.println("Rabu");
        } else if (day == 4) {
            System.out.println("Kamis");
        } else if (day == 5) {
            System.out.println("Jumat");
        } else if (day == 6) {
            System.out.println("Sabtu");
        } else {
            System.out.println("Nilai hari tidak valid. Masukkan angka 0 hingga 6.");
        }
        // Menutup scanner
        input.close();
    }
}
