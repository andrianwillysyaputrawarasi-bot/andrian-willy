import java.io.FileWriter;
import java.io.IOException;

public class WriteFile {
    
    public void writeData() {
        try {
            FileWriter writer = new FileWriter("data.txt");
            writer.write("Ini adalah isi dari file data.txt\n");
            writer.write("Tugas pertemuan 10: Exception Handling & File I/O\n");
            writer.close();
            System.out.println("File berhasil dibuat dan ditulis.");
        } catch (IOException e) {
            System.out.println("Terjadi kesalahan saat menulis ke file.");
        }
    }
}