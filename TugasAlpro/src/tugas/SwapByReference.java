package tugas;
public class SwapByReference {
    public static void passByValue(int angka) {
        angka = 20;
    }

    public static void passByReference(int[] angka) {
        angka[0] = 30;
    }

    public static void swap(int[] angka) {
        int sementara = angka[0];
        angka[0] = angka[1];
        angka[1] = sementara;
    }

    public static void main(String[] args) {
        int a = 10;
        System.out.println("Sebelum passByValue: a = " + a);
        passByValue(a);
        System.out.println("Setelah passByValue: a = " + a); 

        int[] angkaArray = {15};
        System.out.println("Sebelum passByReference: angkaArray[0] = " + angkaArray[0]);
        passByReference(angkaArray);
        System.out.println("Setelah passByReference: angkaArray[0] = " + angkaArray[0]);

        int[] angkaTukar = {5, 10};
        System.out.println("Sebelum tukar: angka1 = " + angkaTukar[0] + ", angka2 = " + angkaTukar[1]);
        swap(angkaTukar);
        System.out.println("Setelah tukar: angka1 = " + angkaTukar[0] + ", angka2 = " + angkaTukar[1]); // Output: 10, 5
    }
}