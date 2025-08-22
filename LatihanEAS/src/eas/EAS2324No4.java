package eas;
import java.util.Scanner;
public class EAS2324No4 {
    public static final int panjang_password = 6;
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print(
                "1. Password harus 6 karakter\n" +
                "2. Password terdiri dari huruf dan angka.\n" +
                "3. Password memuat dua angka \n" +
                "Masukkan sebuah password (sesuai ketentuan): ");
        String s = input.nextLine();

        if (is_Valid_Password(s)) {
            System.out.println("Password valid: " + s);
        } else {
            System.out.println("Password tidak valid: " + s);
        }
    }

    public static boolean is_Valid_Password(String password) {
        // Cek panjang password
        if (password.length() != panjang_password) {
            return false;
        }
        int countNumbers = 0;
        for (int i = 0; i < password.length(); i++) {
            char ch = password.charAt(i);

            // Jika bukan huruf atau angka, password tidak valid
            if (!is_Letter(ch) && !is_Numeric(ch)) {
                return false;
            }
            // Hitung jumlah angka
            if (is_Numeric(ch)) {
                countNumbers++;
            }
        }
        // Pastikan terdapat sedikitnya dua angka
        return countNumbers >= 2;
    }

    public static boolean is_Letter(char ch) {
        // Periksa apakah karakter adalah huruf
        return (ch>= 'A' && ch <= 'Z') || (ch >= 'a' && ch <= 'z');
    }

    public static boolean is_Numeric(char ch) {
        // Periksa apakah karakter adalah angka
        return (ch >= '0' && ch <= '9');
    }
}

