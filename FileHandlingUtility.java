import java.io.File;
import java.io.FileWriter;
import java.io.FileReader;
import java.io.IOException;

public class FileHandlingUtility {

    public static void main(String[] args) {
        try {
            // Create file
            File file = new File("sample.txt");
            if (file.createNewFile()) {
                System.out.println("File created successfully.");
            } else {
                System.out.println("File already exists.");
            }

            // Write to file
            FileWriter writer = new FileWriter("sample.txt");
            writer.write("Hello CodTech Internship!\nThis is File Handling Task.");
            writer.close();
            System.out.println("Data written to file.");

            // Read from file
            FileReader reader = new FileReader("sample.txt");
            int ch;
            System.out.println("Reading file content:");
            while ((ch = reader.read()) != -1) {
                System.out.print((char) ch);
            }
            reader.close();

        } catch (IOException e) {
            System.out.println("An error occurred.");
        }
    }
}
