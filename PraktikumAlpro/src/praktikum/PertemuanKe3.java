package praktikum;
import java.util.Scanner;
public class PertemuanKe3 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Masukkan usia : ");
        double usia = input.nextDouble();
        if(usia >= 18) {
            System.out.println("Masukkan gaji (misal 10 untuk 10 juta) : ");
            double gaji = input.nextDouble();
            if (gaji >10 ) {
                System.out.println("Pendapatan tinggi");
            } else if (gaji >=5 && gaji <= 10) {
                System.out.println("Pendapatan menengah");
            } else if (gaji < 5) {
                System.out.println("Pendapatan rendah");
            }
        } else {
            System.out.println("Umur dibawah 18 tahun");
        }
        
    }
    
}
