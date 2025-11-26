import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class IndexExample {
    public static void main(String[] args) {
        // Create a list of items
        List<String> items = new ArrayList<>();
        items.add("Apple");
        items.add("Banana");
        items.add("Cherry");
        items.add("Date");

        Scanner scanner = new Scanner(System.in);

        System.out.println("Items: " + items);
        System.out.print("Enter an index to retrieve (0 - " + (items.size() - 1) + "): ");

        try {
            int index = scanner.nextInt();

            // Attempting to access the list at the given index
            String item = items.get(index);
            System.out.println("Item at index " + index + ": " + item);

        } catch (IndexOutOfBoundsException e) {
            System.out.println("Error: The index you entered is out of range.");
        } catch (Exception e) {
            System.out.println("Error: Invalid input.");
        }

        scanner.close();
    }
}
