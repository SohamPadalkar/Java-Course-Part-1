
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Scanner;

public class SportStatistics {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int total = 0;
        int lost = 0;
        int won = 0;
        
        System.out.println("File:");
        String fileName = scan.nextLine();
        
        try (Scanner read = new Scanner(Paths.get(fileName))) {
            
            System.out.println("Team:");
            String teamName = scan.nextLine();
            
            while (read.hasNextLine()) {
                String line = read.nextLine();
                
                String[] data = line.split(",");
                
                for (String s : data) {
                    if (s.equals(teamName)) {
                        total++;
                    }
                   
                }
                
                if (data[0].equals(teamName)) {
                    if (Integer.valueOf(data[2]) > Integer.valueOf(data[3])) {
                        won++;
                    } else {
                        lost++;
                    }
                }
                
                if (data[1].equals(teamName)) {
                    if (Integer.valueOf(data[2]) < Integer.valueOf(data[3])) {
                        won++;
                    } else {
                        lost++;
                    }
                }
            }
            System.out.println("Games: " + total);
            System.out.println("Wins: " + won);
            System.out.println("Losses: " + lost);
            
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

}
