package geonal;
import java.util.Scanner;
public class PersamaanLingkaran {
    public static void main(String[] args) {
//       double jumlah = 0;
//       int k=5;
//        do {
//        jumlah += 1.0/k--;
//        System.out.println("jumlah = " + jumlah);
//        } while (k>0);
//        System.out.println("jumlah = " + jumlah);

//int i;
//int j;
//int k;
//for (i = 1; i <= 5; i++) {
//    for (j = 1; j <= 3; j++) {
//        for (k=1;k<= 4; k++) {
//        System.out.print('*');
//            System.out.println();
//       }
//        System.out.println();
//    }
//}

//Scanner input = new Scanner(System.in);
//        System.out.print("Masukkan sebuah bilangan bulat positif : ");
//int num = input.nextInt();
//int sum = 0;
//while (num>0) {
//    sum += num % 10;
//    num /=10;
//}
//System.out.println("Jumlah angka dasar dari" + num + "adalah " + sum);

    Scanner inputx1y1 = new Scanner(System.in);
    System.out.print("Koordinat (x1,y1): ");
    int x1 = inputx1y1.nextInt();
    int y1 = inputx1y1.nextInt(); 
    
    Scanner inputx2y2 = new Scanner (System.in);
    System.out.print("Koordinat (x2,y2): ");
    int x2 = inputx2y2.nextInt();
    int y2 = inputx2y2.nextInt(); 
    
    double m = (y2-y1)/(x2-x1);
    double c = -m*x1 + y1 ;
        System.out.println("PGL adalah y = "+m+"x + "+c);
            
            
        System.out.println(x1);
        System.out.println(y1);
    }
}
