package convert;
import javax.swing.JOptionPane;
public class MengkonversiSuhu {
    public static void main(String[] args) {
        String Celcius = JOptionPane.showInputDialog("Masukkan suhu dalam Celcius :");
        int a = Integer.parseInt(Celcius);

        float Reamur = (float) ((4.0/5.0)*a);
        float Fahrenheit = (float) (((9.0/5.0)*a) + 32);
        float Kelvin = a + 273;
        
        JOptionPane.showMessageDialog(null, a + " Celcius merupakan " + Kelvin + " Kelvin, " + Reamur + " Reamur, dan " + Fahrenheit + " Fahrenheit");
    } 
}  
