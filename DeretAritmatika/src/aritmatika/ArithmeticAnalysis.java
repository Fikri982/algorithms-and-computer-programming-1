package aritmatika;
public class ArithmeticAnalysis {
    public static int calculateSum(int a, int d, int n) {
        int sum = 0;
        for(int i = 0; i < n; i++) {
            sum += a + (i * d);
        }
        return sum;
    }
    
    public static void main(String[] args) {
        int result = calculateSum(2, 3, 5);
        System.out.println("Hasil: " + result);
    }
    
}
