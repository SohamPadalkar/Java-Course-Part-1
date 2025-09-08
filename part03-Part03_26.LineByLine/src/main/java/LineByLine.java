
import java.util.Scanner;

public class LineByLine {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            String line = scanner.nextLine();

            // 2. Check for the exit condition (an empty line)
            if (line.isEmpty()) {
                break;
            }

            // 3. Split by one or more whitespaces for cleaner output
            String[] pieces = line.split("\\s+");
            
            for (int i = 0; i < pieces.length; i++){
                System.out.println(pieces[i]);
            }
        }
        
        // It's good practice to close the scanner when you're done with it
        scanner.close();
    }
}
