package eas;
import java.util.Scanner;

public class EAS2324No5 {
    public static void main(String[] args) {
        System.out.print("Masukkan ukuran array 2D (m x n): ");
        Scanner scanner = new Scanner(System.in);
        int m = scanner.nextInt();
        int n = scanner.nextInt();
        int[][] array = new int[m][n];
        // variabel genapGanjil adalah array 1D untuk menyimpan banyaknya bil genap dan ganjil dari array 2D
        int[] genapGanjil = {0, 0}; 
        isiArray(array);
        genapGanjil = hitungGenapGanjil(array);

        // Menampilkan output
        System.out.println("Jumlah angka genap: " + genapGanjil[0]);
        System.out.println("Jumlah angka ganjil: " + genapGanjil[1]);
    }
    
    public static void isiArray(int[][] a) {
        Scanner scanner = new Scanner(System.in);
        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < a[0].length; j++) {
                System.out.print("array [" + i + "][" + j + "]: ");
                a[i][j] = scanner.nextInt();
            }
        }        
    }
    // Method untuk menghitung jumlah angka genap dan ganjil dalam array 2D
    public static int[] hitungGenapGanjil(int[][] a) {
        int[] banyakGenapGanjil = {0, 0};
        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < a[0].length; j++) {
                if (a[i][j] % 2 == 0) {
                    banyakGenapGanjil[0]++; // Increment angka genap
                } else {
                    banyakGenapGanjil[1]++; // Increment angka ganjil
                }
            }
        }
        return banyakGenapGanjil;
    }
}
