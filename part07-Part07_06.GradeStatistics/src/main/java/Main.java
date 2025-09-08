
import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Integer> points = new ArrayList<>();
        ArrayList<Integer> grades = new ArrayList<>();

        System.out.println("Enter point totals, -1 stops:");

        // Read input from the user
        while (true) {
            int input = scanner.nextInt();
            if (input == -1) {
                break;
            }

            if (input >= 0 && input <= 100) {
                points.add(input);
            }
        }

        int sumAll = 0;
        int countAll = 0;
        int sumPassing = 0;
        int countPassing = 0;
        int[] gradeCounts = new int[6]; // To store counts for grades 0-5

        // Process the collected points
        for (int p : points) {
            sumAll += p;
            countAll++;

            if (p >= 50) {
                sumPassing += p;
                countPassing++;
            }

            // Determine grade and increment the corresponding counter
            if (p < 50) {
                gradeCounts[0]++;
            } else if (p < 60) {
                gradeCounts[1]++;
            } else if (p < 70) {
                gradeCounts[2]++;
            } else if (p < 80) {
                gradeCounts[3]++;
            } else if (p < 90) {
                gradeCounts[4]++;
            } else {
                gradeCounts[5]++;
            }
        }

        // --- Calculations and Output ---

        // 1. Point average (all)
        double averageAll = (double) sumAll / countAll;
        System.out.println("Point average (all): " + averageAll);

        // 2. Point average (passing)
        if (countPassing == 0) {
            System.out.println("Point average (passing): -");
        } else {
            double averagePassing = (double) sumPassing / countPassing;
            System.out.println("Point average (passing): " + averagePassing);
        }

        // 3. Pass percentage
        double passPercentage = 100.0 * countPassing / countAll;
        System.out.println("Pass percentage: " + passPercentage);

        // 4. Grade distribution
        System.out.println("Grade distribution:");
        for (int i = 5; i >= 0; i--) {
            System.out.print(i + ": ");
            for (int j = 0; j < gradeCounts[i]; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
