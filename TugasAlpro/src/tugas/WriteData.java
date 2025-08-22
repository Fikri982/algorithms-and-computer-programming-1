package tugas;
import java.io.*;
public class WriteData {
    public static void main(String[] args) throws IOException {
        File file = new File("scores.txt");
        if (file.exists()) {
            System.out.println("File sudah ada");
            System.exit(1);
        }
        
        PrintWriter output = new PrintWriter(file);
        output.print("M Fikri H ");
        output.println(90);
        output.print("M Farhan J ");
        output.println(85);
        output.close();
        
        BufferedReader reader = new BufferedReader(new FileReader(file));
        System.out.println("Isi file:");
        String line;
        while ((line = reader.readLine()) != null) {
            System.out.println(line);
        }
        reader.close();
    }
}
