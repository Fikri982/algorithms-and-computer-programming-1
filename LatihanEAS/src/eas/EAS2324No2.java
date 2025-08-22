package eas;
import java.util.Scanner;
public class EAS2324No2 {
public static void HitungMundur(int N) {
        // Basis rekursi: Jika N mencapai 0, cetak "STOP"
        if (N == 0) {
            System.out.print("STOP ");
            return;
        }
        if(N>0) {
            // Cetak nilai saat ini
        System.out.print(N + ", ");
        // Panggil rekursif untuk N - 1
        HitungMundur(N - 1);
        } else {
            return;
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Masukkan angka : ");
        int angka = input.nextInt();
        HitungMundur(angka);
    }
}
