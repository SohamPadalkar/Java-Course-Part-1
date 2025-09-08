
import java.util.Scanner;

public class RepeatingBreakingAndRemembering {

    public static void main(String[] args) {

        // This exercise is worth five exercise points, and it is 
        // gradually extended part by part.
        // If you want, you can send this exercise to the server
        // when it's just partially done. In that case the server will complain about 
        // the parts you haven't done, but you'll get points for the finished parts.
        Scanner scanner = new Scanner(System.in);
        int sum = 0;
        int count = 0;
        int evenCount = 0;
        int oddCount = 0;

        System.out.println("Give numbers:");
        while (true) {
            int num = scanner.nextInt();

            if (num == -1) {
                System.out.println("Thx! Bye!");
                break;
            }

            sum += num;
            count++;

            if (num % 2 == 0) {
                evenCount++;
            } else {
                oddCount++;
            }
        }

        System.out.println("Sum: " + sum);
        System.out.println("Numbers: " + count);

        if (count == 0) {
            System.out.println("Average: 0.0");
        } else {
            System.out.println("Average: " + (1.0 * sum / count));
        }

        System.out.println("Even: " + evenCount);
        System.out.println("Odd: " + oddCount);

        scanner.close();
    }
}
