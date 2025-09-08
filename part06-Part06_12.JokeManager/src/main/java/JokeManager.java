
import java.util.ArrayList;
import java.util.Random;

/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
/**
 *
 * @author Vilas
 */
public class JokeManager {

    private ArrayList<String> list;

    public JokeManager() {
        this.list = new ArrayList<>();

    }

    public void addJoke(String joke) {
        list.add(joke);
    }

    public String drawJoke() {
        if (list.isEmpty()) {

            return "Jokes are in short supply.";
        } else {
            Random rand = new Random(); // 2. Create a Random object
            int index = rand.nextInt(list.size()); // 3. Get a random index
            return list.get(index);
        }
    }
    
    public void printJokes() {
        for (String s : list) {
            System.out.println(s);
        }
    }
}
