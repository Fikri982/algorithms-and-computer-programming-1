package convert;
import java.util.Scanner;
public class JamMenitDetik {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Masukkan Detik : ");
        int S = input.nextInt();
        
        int Jam = S / 3600;
        int Menit = (S % 3600) / 60;
        int Detik = S % 60; 

        System.out.println(Jam + " Jam");
        System.out.println(Menit + " Menit");
        System.out.println(Detik+ " Detik");
        System.out.println(S + " Detik adalah " + Jam + " jam dan " + Menit + " menit dan " + Detik + " detik");
    }  
}
