import java.io.FileReader;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class ReadFile {
    
    public void readData() {
        try {
            FileReader file = new FileReader("data.txt");
            Scanner reader = new Scanner(file);

            System.out.println("\nIsi file data.txt:");
            while (reader.hasNextLine()) {
                System.out.println(reader.nextLine());
            }

            reader.close();
        } catch (FileNotFoundException e) {
            System.out.println("File tidak ditemukan.");
        }
    }
}