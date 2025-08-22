package pgs;
import java.util.Scanner;

public class GarisSinggung {
    public static long faktorial(int n) {
        long hasil = 1;
        for (int i = 1; i <= n; i++) {
            hasil *= i;
        }
        return hasil;
    }

    public static long kombinasi(int n, int r) {
        if (r > n - r) r = n - r; // Meminimalkan jumlah perkalian
        long hasil = 1;
        for (int i = 0; i < r; i++) {
            hasil *= (n - i);
            hasil /= (i + 1);
        }
        return hasil;
    }

    public static long permutasi(int n, int r) {
        long hasil = 1;
        for (int i = 0; i < r; i++) {
            hasil *= (n - i);
        }
        return hasil;
    }

    public static void main(String[] args) {
        Scanner inp = new Scanner(System.in);
        System.out.print("Masukkan nilai n : ");
        int n = inp.nextInt();
        System.out.print("Masukkan nilai r : ");
        int r = inp.nextInt();

        if (n < 0 || r < 0) {
            System.out.println("Input tidak valid (bernilai negatif)");
            return; 
        } else if (r > n) {
            System.out.println("Input tidak valid (r > n)");
            return;
        }

        long hasilKombinasi = kombinasi(n, r);
        long hasilPermutasi = permutasi(n, r);

        System.out.println("Kombinasi (" + n + "," + r + "): " + hasilKombinasi);
        System.out.println("Permutasi (" + n + "," + r + "): " + hasilPermutasi);
    }
}
