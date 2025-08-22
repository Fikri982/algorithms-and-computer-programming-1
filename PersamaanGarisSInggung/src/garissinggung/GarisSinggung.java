package garissinggung;
public class GarisSinggung {
    public static void main(String[] args) {
        // Titik pertama (x1, y1)
        int x1 = 2, y1 = 3;
        // Titik kedua (x2, y2)
        int x2 = 5, y2 = 7;
        // Hitung gradien garis pertama
        double m1 = (double)(y2 - y1) / (x2 - x1);
        // Hitung gradien garis tegak lurus
        double m2 = -1 / m1;
        // Pilih salah satu titik (misal, titik pertama) dan gunakan bentuk titik-gradien
        String persamaanGaris = "y - " + y1 + " = " + m2 + " * (x - " + x1 + ")";
        System.out.println("Persamaan garis singgung yang tegak lurus: " + persamaanGaris);
    }
}