
import java.util.Scanner;

/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author Vilas
 */
public class UserInterface {
    
    private JokeManager jokeManager;
    private Scanner scan;
    
    public UserInterface(JokeManager jokeManager, Scanner scan) {
        this.jokeManager = jokeManager;
        this.scan = scan;
    }
    
    public void start() {
    
        while (true) {
            
            System.out.println("Commands:");
            System.out.println("1 - add a joke");
            System.out.println("2 - draw a joke");
            System.out.println("3 - list jokes");
            System.out.println("X - stop");
            String command = scan.nextLine();
            
            if (command.equals("X")) {
                break;
            } else if (command.equals("1")) {
                System.out.println("Write the joke to be added:");
                String joke = scan.nextLine();
                jokeManager.addJoke(joke);
                continue;
            } else if (command.equals("2")) {
                System.out.println(jokeManager.drawJoke());
                continue;
            } else if (command.equals("3")) {
                System.out.println("Printing the jokes.");
                jokeManager.printJokes();
                continue;
            }
            
        }
    }
            
}
