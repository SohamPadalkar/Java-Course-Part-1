
import java.util.Scanner;

public class AVClub {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        while (true) {
            // Read the next full line of input.
            String line = scanner.nextLine();

            // If the line is empty, break out of the loop.
            if (line.isEmpty()) {
                break;
            }

            // Split the line into an array of words. The " " is the delimiter.
            String[] words = line.split(" ");

            // Loop through each word in the array.
            for (String word : words) {
                // Check if the word contains the substring "av".
                if (word.contains("av")) {
                    // If it does, print the word.
                    System.out.println(word);
                }
            }
        }
    }
}
