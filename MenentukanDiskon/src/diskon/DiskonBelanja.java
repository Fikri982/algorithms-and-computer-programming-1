package diskon;
import java.util.Scanner;
public class DiskonBelanja {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Masukkan total belanja anda : ");
        double TotalBelanja = input.nextDouble();
        
        if (TotalBelanja > 200000 && TotalBelanja <= 500000) {
            double Silver = TotalBelanja * 2 / 100;
            double TotalBayarSilver = TotalBelanja - Silver;
            System.out.println("anda mendapat potongan member Silver sebesar 2%");
            System.out.println("Total belanja anda adalah : " + TotalBelanja);
            System.out.println("potongan diskon member adalah : " + Silver);
            System.out.println("Total Bayar anda adalah : " + TotalBayarSilver);
        } else if (TotalBelanja > 500000 && TotalBelanja <= 1000000) {
            double Gold = TotalBelanja * 5 / 100;
            double TotalBayarGold = TotalBelanja - Gold;
            System.out.println("anda mendapat potongan member Gold sebesar 5%");
            System.out.println("Total belanja anda adalah : " + TotalBelanja);
            System.out.println("potongan diskon member adalah : " + Gold);
            System.out.println("Total Bayar anda adalah : " + TotalBayarGold);
        } else if (TotalBelanja > 1000000) {
            double Platinum = TotalBelanja * 10 / 100;
            double TotalBayarPlatinum = TotalBelanja - Platinum;
            System.out.println("anda mendapat potongan member Platinum sebesar 10%");
            System.out.println("Total belanja anda adalah : " + TotalBelanja);
            System.out.println("potongan diskon member adalah : " + Platinum);
            System.out.println("Total Bayar anda adalah : " + TotalBayarPlatinum);
        } else {
            System.out.println("Total Belanjaan anda tidak mendapat diskon");
        }
    }   
}
