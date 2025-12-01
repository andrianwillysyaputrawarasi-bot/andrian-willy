public class Main {
    public static void main(String[] args) {
        
        WriteFile writer = new WriteFile();
        ReadFile reader = new ReadFile();
        
        writer.writeData();
        
        reader.readData();
        
        System.out.println("\nProgram selesai.");
    }
}