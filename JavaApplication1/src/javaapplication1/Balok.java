package javaapplication1;
import java.util.Scanner;
public class Balok {
    public static boolean Palindrom(String cekKata) {
        int jumlahKata = cekKata.length();
        for (int i = 0; i < jumlahKata / 2; i++) {
            if (cekKata.charAt(i) != cekKata.charAt(jumlahKata - 1 - i)) {
                return false;
            }
        }
        return true;
    }
    
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Masukkan sebuah string: ");
        String kata = input.nextLine();
        kata = kata.toLowerCase();
        
         if (Palindrom(kata)) {
            System.out.println(kata + " termasuk palindrom.");
        } else {
            System.out.println(kata + " bukan termasuk palindrom.");
        }
    }
}
