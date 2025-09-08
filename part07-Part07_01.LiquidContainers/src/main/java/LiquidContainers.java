
import java.util.Scanner;

public class LiquidContainers {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int firstVolume = 0;
        int secondVolume = 0;

        while (true) {
            System.out.println("First: " + firstVolume + "/100");
            System.out.println("Second: " + secondVolume + "/100");

            String input = scan.nextLine();
            if (input.equals("quit")) {
                break;
            }

            String[] pieces = input.split(" ");
            String command = pieces[0];
            int amount = Integer.valueOf(pieces[1]);

            if (command.equals("add")) {
                if (amount < 0) {
                    continue;
                }
                firstVolume += amount;
                if (firstVolume > 100) {
                    firstVolume = 100;
                }
            }

            if (command.equals("move")) {
                if (amount < 0) {
                    continue;
                }

                // Determine the real amount that can be moved
                int amountToMove = amount;
                if (amountToMove > firstVolume) {
                    amountToMove = firstVolume;
                }

                // Update the volumes
                firstVolume -= amountToMove;
                secondVolume += amountToMove;

                // Check for overflow in the second container
                if (secondVolume > 100) {
                    secondVolume = 100;
                }
            }

            if (command.equals("remove")) {
                if (amount < 0) {
                    continue;
                }

                secondVolume -= amount;

                if (secondVolume < 0) {
                    secondVolume = 0;
                }
            }
        }
    }
}

