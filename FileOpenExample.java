import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class FileOpenExample {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a filename to open: ");
        String filename = input.nextLine();

        try {
            File file = new File(filename);
            Scanner fileReader = new Scanner(file);

            System.out.println("\nFile opened successfully! Contents:\n");

            while (fileReader.hasNextLine()) {
                System.out.println(fileReader.nextLine());
            }

            fileReader.close();

        } catch (FileNotFoundException e) {
            System.out.println("Error: File not found. Please check the filename and try again.");
        }

        input.close();
    }
}
