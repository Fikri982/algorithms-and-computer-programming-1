package eas;
import java.util.Scanner;
public class tescode {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Masukkan angka pertama: ");
        int a = input.nextInt();
        System.out.print("Masukkan angka kedua: ");
        int b = input.nextInt();
        int hasil = perkalian(a,b);
        System.out.println("hasil perkalian " + a + " dan " + b + " adalah : " + hasil);
    }
    public static int perkalian(int a, int b) {
        if (a == 0 || b == 0) {
            return 0;
        } else if (b>0) {
            return a + perkalian(a, b-1);
        } else {
            return -a + perkalian(a,b+1);
        }
    }
}
