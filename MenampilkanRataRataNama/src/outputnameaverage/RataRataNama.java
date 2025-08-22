package outputnameaverage;
import java.util.Scanner;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class RataRataNama {
    public static void main(String[] args) throws IOException {
        Scanner input = new Scanner(System.in);
        System.out.print("Masukkan angka pertama : ");
        double AngkaPertama = input.nextDouble();
        System.out.print("Masukkan angka kedua : ");
        double AngkaKedua = input.nextDouble();
        System.out.print("Masukkan angka ketiga : ");
        double AngkaKetiga = input.nextDouble();
        
        System.out.print("Masukkan nama Anda : ");
        BufferedReader Baca = new BufferedReader(new InputStreamReader(System.in));
        String Nama = Baca.readLine();
        
        double Hasil = (AngkaPertama+AngkaKedua+AngkaKetiga)/3.0;
        
        System.out.print("Halo " + Nama + ", rata-rata dari ketiga angka tersebut adalah " + Hasil);   
    }
}
