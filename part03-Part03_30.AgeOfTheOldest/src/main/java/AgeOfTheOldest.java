
import java.util.Scanner;

public class AgeOfTheOldest {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int oldest = 0;
        String oldestPerson = "haha";

        while (true) {
            
            String input = scanner.nextLine();
            if (input.isEmpty()) {
                break;
            }
            
            
            String[] pieces = input.split(",");
            if (Integer.valueOf(pieces[1]) > oldest) {
                oldestPerson = pieces[0];
            }
            
        }
        
        System.out.println("Name of the oldest: " + oldestPerson);
    }
}
