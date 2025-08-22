package eas;
import java.util.Scanner;
public class EAS2324No3 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);      
        System.out.print("Nilai N = " );
        int N = input.nextInt(); // 3
        int Hasil = aneh(N);
        System.out.println("Hasilnya adalah: " +Hasil);
    }
   public static int aneh(int k) { // k=3
        if (k > 0) 
           return k + aneh(k - 1); // 3 + aneh(2) + aneh(1)
        else 
             return 0;        
   }
}

