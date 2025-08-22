package eas;
import java.util.Scanner;
public class EAS2324No1 {
    public static boolean isPalindrome(String s) {
        s = s.replaceAll("\\s+", "").toLowerCase(); // Menghapus spasi dan mengubah menjadi huruf kecil
        if (s.length() <= 1) { // Jika panjang string 0 atau 1 maka disebut palindrom
            return true;
        }
        if (s.charAt(0) != s.charAt(s.length() - 1)) {  // Periksa karakter pertama dan terakhir
            return false; // Jika tidak sama, bukan palindrome
        }
        return isPalindrome(s.substring(1, s.length() - 1)); // Menghapus string pertama dan terakhir
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Masukkan string : ");
        String kata = input.nextLine();
        boolean hasil = isPalindrome(kata);

        // Tampilkan hasil
        if (hasil) {
            System.out.println(kata + " adalah palindrom.");
        } else {
            System.out.println(kata + " bukan palindrom.");
        }
    }
}
