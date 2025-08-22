package jumlahhari;
import java.util.Scanner;
public class HariDalamBulan {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
       System.out.print("Masukkan bulan (1-12) : ");
        int Bulan = input.nextInt();
        int Hari = 0;
        int Tahun = 0;
        switch(Bulan) {
            case 1: case 3: case 5: case 7: case 8: case 10: case 12:
                Hari = 31;
                break;
            case 4: case 6: case 9: case 11:
                Hari = 30;
                break;
            case 2:
                System.out.print("Masukkan tahun: ");
                Tahun = input.nextInt();
                if ((Tahun % 4 == 0 && Tahun % 100 != 0) || (Tahun % 400 == 0)) {
                    Hari = 29;
                } else {
                    Hari = 28;
                }
                break;
            default:
                System.out.println("Kode bulan tidak valid!");
                break;
        }
        
        String namaBulan;
        switch(Bulan) {
            case 1:
                namaBulan = "Januari";
                break;
            case 2:
                namaBulan = "Februari";
                break;
            case 3:
                namaBulan = "Maret";
                break;
            case 4:
                namaBulan = "April";
                break;
            case 5:
                namaBulan = "Mei";
                break;
            case 6:
                namaBulan = "Juni";
                break;
            case 7:
                namaBulan = "Juli";
                break;
            case 8:
                namaBulan = "Agustus";
                break;
            case 9:
                namaBulan = "September";
                break;
            case 10:
                namaBulan = "Oktober";
                break;
            case 11:
                namaBulan = "November";
                break;
            case 12:
                namaBulan = "Desember";
                break;
            default:
                namaBulan = "Tidak diketahui";
                break;
        }
        if (Bulan == 2) {
            System.out.println("Jumlah hari pada bulan " + namaBulan + " tahun " + Tahun + " adalah " + Hari + " Hari");
        } else {
            System.out.println("Jumlah hari pada bulan " + namaBulan + " adalah " + Hari + " Hari");
        }
    }   
}   
