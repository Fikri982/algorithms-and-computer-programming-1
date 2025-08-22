package kuadrat;
import java.util.Scanner;
public class AkarKuadrat {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.print("Koefisien dari ax^2 : ");
        double KoefisienA = input.nextDouble();
        System.out.print("Koefisien dari bx : ");
        double KoefisienB = input.nextDouble();
        System.out.print("Koefisien dari c : ");
        double KoefisienC = input.nextDouble();
        
        System.out.println("Persamaan kuadrat : " +KoefisienA+ "x^2 + " +KoefisienB+ "x + " +KoefisienC+ " = 0");
        
        double Diskriminan = (KoefisienB * KoefisienB) - (4*KoefisienA*KoefisienC);
        if (Diskriminan > 0) {
            System.out.println("Diskriminan > 0 : " + Diskriminan + " > 0");
            System.out.println("Akar real berbeda");
        } else if (Diskriminan < 0) {
            System.out.println("Diskriminan < 0 : " + Diskriminan + " < 0");
            System.out.println("Akar real imaginer");
        } else {
            System.out.println("Diskriminan = 0 : " + Diskriminan + " = 0");
            System.out.println("Akar real kembar");
        }
    }   
}
