package kalkulator;
import javax.swing.JOptionPane;
public class KalkulatorSederhana {
    public static void main(String[] args) {
        String angka = JOptionPane.showInputDialog("Masukkan jumlah angka :");
        int n = Integer.parseInt(angka);
        double[] arr = new double[n]; 
        for (int i = 0; i < n; i++) {
            arr[i] = Double.parseDouble(JOptionPane.showInputDialog(null, "Angka ke-" + (i + 1)));
        }   
    }
    
    public static double perkalian (double[] array) {
        
        return 0;      
    }
    
    public static double pembagian (double[] array) {
        
        return 0;      
    }
    
    public static double penambahan (double[] array) {
        
        return 0;      
    }
    
    public static double pengurangan (double[] array) {
        
        return 0;      
    }
    
    public static double modulus (double[] array) {
        
        return 0;      
    }   
}
