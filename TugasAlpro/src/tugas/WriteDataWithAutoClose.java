package tugas;
import java.io.*;
public class WriteDataWithAutoClose {
    public static void main(String[] args) throws Exception{
        java.io.File file = new java.io.File("nilai.txt");
        if (file.exists()) {
            System.out.println("File already exists");
            System.exit(0);
        }
        
        try (
            java.io.PrintWriter output = new java.io.PrintWriter(file);
        ) {
            output.print("M Fikri H ");
            output.println(100);
            output.print("M Farhan J ");
            output.println(90);
        }

        System.out.println("Isi file:");
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
        }
    }
}
