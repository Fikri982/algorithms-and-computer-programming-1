package segitiga;
import java.util.Scanner;
public class JenisSegitiga {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Masukkan koordinat titik pertama (x1, y1): ");
        double X1 = input.nextDouble();
        double Y1 = input.nextDouble();
        
        System.out.print("Masukkan koordinat titik kedua (x2, y2): ");
        double X2 = input.nextDouble();
        double Y2 = input.nextDouble();
        
        System.out.print("Masukkan koordinat titik ketiga (x3, y3): ");
        double X3 =input.nextDouble();
        double Y3= input.nextDouble();
        
        double a = Math.sqrt((X2-X1)*(X2-X1)+(Y2-Y1)*(Y2-Y1));
        double b = Math.sqrt((X3-X2)*(X3-X2)+(Y3-Y2)*(Y3-Y2));
        double c = Math.sqrt((X1-X3)*(X1-X3)+(Y1-Y3)*(Y1-Y3));
        
        if (a+b>c && b+c>a && a+c>b) {
            if (a == b && b == c && a == c) {
                System.out.println("Segitiga sama sisi");
            } else if (a == b || b == c || a == c) {
                System.out.println("Segitiga sama kaki");
            } else if (a != b && b != c && a != c) {
                System.out.println("Segitiga sembarang");
            }
        } else {
            System.out.println("Titik tidak membentuk segitiga");
        }
    }
}
