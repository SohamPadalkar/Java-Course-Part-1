
import java.util.ArrayList;
import java.util.Scanner;

public class IndexOfSmallest {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int smallest = 0;

        // implement here a program that reads user input
        // until the user enters 9999
        ArrayList<Integer> list = new ArrayList<>();

        while (true) {
            int num = scanner.nextInt();
            if (num == 9999) {
                break;
            }
            list.add(num);
        }

        // after that, the program prints the smallest number
        // and its index -- the smallest number
        // might appear multiple times
        smallest = list.get(0);
        for (int n : list) {
            if (n < smallest) {
                smallest = n;
            }
        }

        // Step 3: Print the smallest number
        System.out.println("Smallest number: " + smallest);

        // Step 4: Print indices where the smallest number occurs
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i) == smallest) {
                System.out.println("Found at index: " + i);
            }
        }

    }

}
