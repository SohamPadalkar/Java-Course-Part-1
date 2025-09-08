
import java.util.ArrayList;

/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
/**
 *
 * @author Vilas
 */
public class Room {

    private ArrayList<Person> list = new ArrayList<>();

    public void add(Person person) {
        list.add(person);
    }

    public boolean isEmpty() {
        return list.isEmpty();
    }

    public ArrayList<Person> getPersons() {

        return list;

    }

    public Person shortest() {

        if (list.isEmpty()) {
            return null;
        }

        Person shortestPerson = this.list.get(0);

        for (Person p : list) {
            // 4. If we find a person shorter than our current shortest...
            if (p.getHeight() < shortestPerson.getHeight()) {
                // ...they become the new shortest.
                shortestPerson = p;
            }
        }
        return shortestPerson;
    }
    
    public Person take() {
        
        if (this.list.isEmpty()) {
            return null;
        }
        
        Person shortestPerson = this.shortest();
        list.remove(this.shortest());
        return shortestPerson;
    }

}
