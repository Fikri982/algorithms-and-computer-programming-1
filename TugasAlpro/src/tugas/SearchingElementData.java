package tugas;
import java.util.Scanner;
public class SearchingElementData {
  public static void main(String args[]) {
    Scanner input = new Scanner(System.in);
    int arr_count;
    System.out.print("Input jumlah element Array: ");
    arr_count = input.nextInt();
    int[] arr = new int[arr_count]; //5

    System.out.println("Input " + arr_count + " angka: ");

    for (int i = 0; i < arr.length; i++) {
      arr[i] = input.nextInt(); // 2 2 2 3 3
    }
    System.out.print("Input angka yang akan dicari: ");
    int num = input.nextInt(); // 4

    searchNumber(arr, num);
  }

  public static void searchNumber(int[] arr, int num) {
    int count = 0;
    System.out.println("Mencari angka " + num + " :");
    for (int i = 0; i < arr.length; i++) {
      if (arr[i] == num) {
          System.out.println("berada di index ke-" + i);
          count++;
        }
      }   
    if (count == 0) {
      System.out.println("Angka tidak ditemukan");
    }
  }
}
