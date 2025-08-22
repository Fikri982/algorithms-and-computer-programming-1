package eas2024;
import java.util.Scanner;
public class SoalNo2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Masukkan jumlah baris (M): ");
        int M = input.nextInt();
        System.out.print("Masukkan jumlah kolom (N): ");
        int N = input.nextInt();
        int[][] matrix = new int[M][N];

        System.out.println("Masukkan nilai matriks:");
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                System.out.print("Nilai [" + i + "][" + j + "]: ");
                matrix[i][j] = input.nextInt();
            }
        }

        int[] minimum = minArray(matrix);

        System.out.println("Array Minimum (nilai minimum tiap baris):");
        for (int i = 0; i < minimum.length; i++) {
            System.out.println("Baris " + i + ": " + minimum[i]);
        }
    }

    public static int[] minArray(int[][] matrix) {
        int[] minimum = new int[matrix.length];
        for (int i = 0; i < matrix.length; i++) {
            minimum[i] = matrix[i][0];
            for (int j = 1; j < matrix[i].length; j++) {
                if (matrix[i][j] < minimum[i]) {
                    minimum[i] = matrix[i][j];
                }
            }
        }
        return minimum;
    }
}
