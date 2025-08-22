package tugas;
import java.util.Scanner;
public class SelectionSort {  
    public static void selectionSort(int[] arr) {  
        int n = arr.length;    
        for (int i = 0; i < n - 1; i++) {  
            int minIndex = i;  
            for (int j = i + 1; j < n; j++) {  
                if (arr[j] < arr[minIndex]) {  
                    minIndex = j;  
                }  
            }  
            int temp = arr[minIndex];  
            arr[minIndex] = arr[i];  
            arr[i] = temp;  
        }  
    }  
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
        System.out.println("Sebelum Selection sort:");  
        for (int num : arr) {  
            System.out.print(num + " ");  
        }  
        selectionSort(arr);  
        System.out.println(" ");
        System.out.println("Sesudah Selection sort:");  
        for (int num : arr) {  
            System.out.print(num + " ");  
        }  
    }  
}  