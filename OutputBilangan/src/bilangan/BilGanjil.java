package bilangan;
public class BilGanjil {
    public static void main(String[] args) {
        System.out.println("Bilangan ganjil dari 0-100 adalah ");
        for(int i = 0; i <= 100; i++) {
            if(i%2 == 0)
                continue;
            System.out.print(i + " ");
        }
    }   
}
