package kelinci;
public class Fibonacci {
    public static int hitungPasanganKelinci(int bulan) {
        if (bulan == 1 || bulan == 2) {
            return 1;
        }
        return hitungPasanganKelinci(bulan - 1) + hitungPasanganKelinci(bulan - 2);
    }

    public static void main(String[] args) {
        int bulan = 12;
        int jumlahPasangan = hitungPasanganKelinci(bulan);
        System.out.println("Jumlah pasangan kelinci pada akhir bulan ke-" + bulan + " adalah: " + jumlahPasangan);
    }
}
