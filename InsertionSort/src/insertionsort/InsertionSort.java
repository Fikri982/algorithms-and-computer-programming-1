package insertionsort;
public class InsertionSort {
   public static void main(String[] args) {
        // Array contoh yang akan diurutkan
        int[] arr = {64, 34, 25, 12, 22};
        
        System.out.println("Array sebelum diurutkan:");
        printArray(arr);
        
        // Proses insertion sort
        for (int i = 1; i < arr.length; i++) {
            int key = arr[i];  // Ambil elemen saat ini
            int j = i - 1;     // Index untuk perbandingan
            
            // Pindahkan elemen yang lebih besar dari key
            // ke posisi satu langkah di depan posisi saat ini
            while (j >= 0 && arr[j] > key) {
                arr[j + 1] = arr[j];
                j = j - 1;
            }
            arr[j + 1] = key;
            
            // Tampilkan proses pengurutan
            System.out.println("\nLangkah " + i + ":");
            printArray(arr);
        }
        
        System.out.println("\nArray setelah diurutkan:");
        printArray(arr);
    }
    
    // Method untuk mencetak array
    public static void printArray(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }
}

