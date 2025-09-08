
import java.util.ArrayList;
import java.util.Scanner;

public class PersonalDetails {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int count = 0;
        int sum = 0;
        int maxLength = 0;
        String longestName = "haha";
        
        while (true) {
            
            String input = scanner.nextLine();
            
            if (input.isEmpty()) {
                break;
                
            }
            
            String[] pieces = input.split(",");
            if (pieces[0].length() > maxLength) {
                maxLength = pieces[0].length();
                longestName = pieces[0];
                
            }
            sum += Integer.valueOf(pieces[1]);
            count++;
            
        } 
        
        System.out.println("Longest name: " + longestName);
        System.out.println("Average of the birth years: " + ((double)sum / count));
    }
}
