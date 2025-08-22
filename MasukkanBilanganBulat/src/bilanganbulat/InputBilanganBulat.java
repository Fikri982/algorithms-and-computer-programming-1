package bilanganbulat;
import java.util.Scanner;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
public class InputBilanganBulat {
    public static void main(String[] args) throws IOException {
        Scanner input = new Scanner(System.in);
        System.out.print("Masukkan bilangan pertama : ");
        double BilPertama = input.nextDouble();
        
        System.out.print("Masukkan bilangan kedua : ");
        BufferedReader baca = new BufferedReader( new InputStreamReader(System.in));
        int BilKedua = Integer.parseInt(baca.readLine());
        
        double Penjumlahan = BilPertama + BilKedua;
        double Pengurangan = BilPertama - BilKedua;
        double Perkalian = BilPertama * BilKedua;
        double Pembagian = BilPertama/BilKedua;
        double Modulo = BilPertama%BilKedua;
       
        System.out.println("Hasil Penjumlahan Bilangan pertama dan kedua adalah " + Penjumlahan);
        System.out.println("Hasil Pengurangan Bilangan pertama dan kedua adalah " + Pengurangan);
        System.out.println("Hasil Perkalian Bilangan pertama dan kedua adalah " + Perkalian);
        System.out.printf("Hasil Pembagian Bilangan pertama dan kedua adalah %.2f \n", Pembagian);
        System.out.println("Hasil Modulo Bilangan pertama dan kedua adalah " + Modulo);
    }
    
}
