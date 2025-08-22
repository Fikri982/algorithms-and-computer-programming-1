package eas2024;
public class SoalNo5 {
    public static void main(String[]args){
        int[] nilai = {87,68,94,98,54,78,85,54,76,87};
        int posisi;
        posisi = indeksElemenMin(nilai);
        System.out.println("Indeks dari elemen terkecil adalah : " + posisi);
    }
   
    public static int indeksElemenMin(int[]nilai){
        int min = nilai[0];
        int indeks = 0;
        for(int i = 1; i < nilai.length; i++){
            if(nilai[i] < min){
                min = nilai[i];
                indeks = i;
            }
        }
        return indeks;
    }
}
