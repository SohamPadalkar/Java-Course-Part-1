
import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        ArrayList<Archive> archives = new ArrayList<>();
        
        while (true) {
            
            System.out.println("Identifier? (empty will stop)");
            String identifier = scanner.nextLine();
            
            if (identifier.isEmpty()) {
                break;
            }
            
            System.out.println("Name? (empty will stop)");
            String name = scanner.nextLine();
            
            if (name.isBlank()){
                break;
            }
            
            
            Archive myArchive = new Archive(identifier, name);
            
            if (!(archives.contains(myArchive))) {
                archives.add(myArchive);
            }
        }
        
        System.out.println("==Items==");
        for (Archive a : archives) {
            System.out.println(a);
        }
    }
}
