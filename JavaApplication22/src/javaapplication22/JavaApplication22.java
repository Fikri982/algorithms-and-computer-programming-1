package javaapplication22;
import java.util.Scanner;
public class JavaApplication22 {
    public static int heksadesimalKeDesimal(String heksadesimal) {
        int desimal = 0;
        int pangkat = 0;

        for (int i = heksadesimal.length() - 1; i >= 0; i--) {
            char karakter = heksadesimal.charAt(i);
            int nilai;
            if (karakter >= '0' && karakter <= '9') {
                nilai = karakter - '0';
            } else if (karakter >= 'a' && karakter <= 'f') {
                nilai = 10 + (karakter - 'a');
            } else if (karakter >= 'A' && karakter <= 'F') {
                nilai = 10 + (karakter - 'A'); 
            } else {
                return -1; 
            }
            desimal += nilai * Math.pow(16, pangkat);
            pangkat++;
        }
        return desimal;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int bilanganDesimal;

        while (true) {
            System.out.print("Masukkan bilangan heksadesimal: ");
            String bilanganHeksadesimal = input.nextLine();

            bilanganDesimal = heksadesimalKeDesimal(bilanganHeksadesimal);
            if (bilanganDesimal != -1) {
                break; 
            } else {
                System.out.println("Input tidak valid. Masukkan bilangan heksadesimal yang benar (0-9 dan a-f/A-F).");
            }
        }

        System.out.println("Bilangan desimalnya adalah " + bilanganDesimal);
        input.close();
    }
}
