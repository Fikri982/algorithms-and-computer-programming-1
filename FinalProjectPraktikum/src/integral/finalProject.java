package integral;
import java.util.Scanner; // import Scanner
public class finalProject {
    public static void main(String[] args) {
       Scanner input = new Scanner(System.in);       
       // Untuk soal a
       double[] x = {0,1,2,3,4,5,6,7,8,9}; // Deklarasi variabel x
       double[] fx = {0,0.5687,0.7909,0.5743,0.135,-0.1802,-0.1802,0.0811,0.2917,0.3031}; // Deklarasi array fungsi fx pada soal
       System.out.printf("Hasil integral dari tabel: %.4f%n", hitungSoalPertama(x, fx)); // Menampilkan output hasil soal a dengan memanggil method hitungSoalPertama(x,fx);
       
       // Untuk soal b
        System.out.print("Masukkan nilai n : ");
        double n = input.nextDouble(); // memasukkan nilai n sebagai interval
        while (n <= 0) { // karena interval harus lebih dari 0
            System.out.println("Error: n harus bernilai positif!");
            System.out.print("Masukkan nilai n : ");
            n = input.nextDouble();
        }
        
        System.out.print("Masukkan nilai a : ");
        double a = input.nextDouble(); // Memasukkan nilai a untuk batas bawah
        System.out.print("Masukkan nilai b : ");
        double b = input.nextDouble(); // Memasukkan nilai b untuk batas atas
        
        System.out.println("Hasil integral 4x+7 dengan pendekatan dari titik ujung kiri : " + PendekatanKiri(a, b, n)); // Output soal b dengan Pendekatan dari kiri
        System.out.println("Hasil integral 4x+7 dengan pendekatan dari titik ujung kanan : " + PendekatanKanan(a, b, n)); // Output soal b dengan Pendekatan dari kanan
        System.out.println("Hasil integral 4x+7 dengan pendekatan dari titik tengah : " + PendekatanTengah(a, b, n)); // Output soal b dengan Pendekatan dari tengah
    }
    
    public static double hitungSoalPertama(double[]x, double []fx) { // Method untuk soal a
        double a = 0; // Batas bawah
        double b = 9; // Batas atas
        double n = 9; // Interval
        double h = (b - a) / n; // menghitung nilai h
        double sum = 0; // variabel untuk menyimpan penjumlahan fx
        for (int i = 0; i <= fx.length - 1; i++) {
            sum += fx[i]; // menjumlahkan semua nilai fx
        }
        return sum * h; // mengembalikan jumlah nilai fx lalu dikalikan dengan nilai h
    }
    
    public static double PendekatanKiri(double a, double b, double n) { // method soal b untuk pendekatan dari kiri
        double h = ( b -a ) / n; // menghitung nilai h
        double sum = 0; // Untuk menyimpan total nilai
        for (int i = 0; i < n; i++) { // looping dari i = 0 hingga kurang dari n
            double x = a + i * h; // menghitung x menggunakan rumus a + i * h
            sum += (4 * x + 7) * h; // Menghitung total nilai dari persamaan 4x+7 lalu dikalikan h
        }
        return sum; // return hasil totalnya
    }
    
    public static double PendekatanTengah(double a, double b, double n) { // Method soal b untuk Pendekatan dari tengah
        double h = (b - a) / n; // menghitung nilai h
        double sum = 0; // Untuk menyimpan total nilai
        for (int i = 0; i < n; i++) { // looping dari i = 0 hingga kurang dari n
            double x = a + (i + 0.5) * h; // menghitung x menggunakan rumus a + (i + 0.5) * h
            sum += (4 * x + 7) * h; // Menghitung total nilai dari persamaan 4x+7 lalu dikalikan h
        }
        return sum; // return hasil totalnya
    }
    
    public static double PendekatanKanan(double a, double b, double n) { // Method soal b untuk Pendekatan dari kanan
        double h = ( b- a) / n; // menghitung nilai h
        double sum = 0; //Untuk menyimpan total nilai
        for(int i = 1; i <= n; i++) { // looping dari i = 1 hingga kurang dari sama dengan n
            double x = a + i * h; // menghitung x menggunakan rumus a + i * h
            sum += (4 * x + 7) * h; // Menghitung total nilai dari persamaan 4x+7 lalu dikalikan h
        }
        return sum; // return hasil totalnya
    }
}
