package mengeceknilai;
import java.util.Scanner;
public class GanjilGenap {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Masukkan nilai : ");
        int Bilangan = input.nextInt();
        String Hasil = (Bilangan % 2 == 1) ? "Ganjil" : "Genap";
        System.out.println("Bilangan tersebut adalah " + Hasil);
    } 
}
