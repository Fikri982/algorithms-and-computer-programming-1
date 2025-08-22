package fpb;
import java.util.Scanner;

public class MencariFPB {
    public static int cariFPB(int m, int n) {
        if (n == 0) {
            return m;
        }
        return cariFPB(n, m % n);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int m, n;
        do {
            System.out.print("Masukkan bilangan pertama (positif): ");
            m = input.nextInt();
            if (m <= 0) {
                System.out.println("Input harus bilangan positif. Silakan coba lagi.");
            }
        } while (m <= 0);
        do {
            System.out.print("Masukkan bilangan kedua (positif): ");
            n = input.nextInt();
            if (n <= 0) {
                System.out.println("Input harus bilangan positif. Silakan coba lagi.");
            }
        } while (n <= 0);
        int fpb = cariFPB(m, n);
        System.out.println("FPB dari " + m + " dan " + n + " adalah: " + fpb);
    }
}
