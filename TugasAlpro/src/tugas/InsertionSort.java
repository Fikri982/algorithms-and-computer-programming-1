package tugas;
import java.util.Scanner;
public class InsertionSort {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Masukkan jumlah elemen array: ");
        int n = input.nextInt();
        int[] arr = new int[n];
        System.out.println("Masukkan angka sebanyak " + n);
        for (int i = 0;i<n;i++) {
            System.out.print("Angka ke-" + (i + 1) +": ");
            arr[i] = input.nextInt();
        }      
        System.out.println("Array awal:");
        cetak(arr);
        
        for (int i = 1; i < arr.length; i++) {
            int k = arr[i];
            int j = i - 1;            
            while (j >= 0 && arr[j] > k) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = k;
            
            System.out.println("\nLangkah " + i + ":");
            cetak(arr);
        }        
        System.out.println("\nArray akhir:");
        cetak(arr);
    }
    
    public static void cetak(int[] arr) {
        for (int n : arr) {
            System.out.print(n + " ");
        }
        System.out.println();
    }
}
