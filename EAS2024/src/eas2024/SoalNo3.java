package eas2024;
import java.util.Scanner;
public class SoalNo3 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Masukkan kalimat : ");
        String kalimat = input.nextLine();
        int hasil = HitungVokal(kalimat);
        System.out.println("Jumlah huruf vokal pada kalimat \"" + kalimat + "\" adalah " + hasil);        
    }
    
    public static int HitungVokal(String kalimat) {
        kalimat = kalimat.toLowerCase();
        int jumlahVokal = 0;
        for(int i = 0; i < kalimat.length(); i++) {
            char huruf = kalimat.charAt(i);
            if (huruf == 'a' || huruf == 'i' || huruf == 'u' 
                    || huruf == 'e' || huruf == 'o')
                jumlahVokal++;
        }
        return jumlahVokal;
    }
}
