package eas2024;
import java.util.Scanner;
public class SoalNo1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Masukkan bilangan pertama : ");
        int m = input.nextInt();
        System.out.print("Masukkan bilangan kedua : ");
        int n = input.nextInt();
        int hasil = kali(m, n);
        System.out.println("Hasil perkaliannya adalah : " + hasil);
    }
    
    public static int kali(int m, int n) {
        if(n == 0)
            return 0;
        return m + kali(m,n-1);
    }
}
