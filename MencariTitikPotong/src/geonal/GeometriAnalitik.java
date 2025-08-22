package geonal;
public class GeometriAnalitik {
    public static void main(String[] args) {
        for(int x = -10; x <= 10; x++) {
            int y1 = 2*x+3;
            int y2 = x + 5;
            if(y1 == y2) {
                System.out.println("x = " + x);
                System.out.println("y = " + y1);
                System.out.println("Titik perpotongan terletak di : (" + x + "," + y1 + ")");
                break;
            }
        }
    }  
}
