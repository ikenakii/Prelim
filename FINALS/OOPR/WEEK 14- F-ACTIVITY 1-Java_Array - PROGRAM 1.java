import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = 0;
        
        while (true) {
            System.out.print("Enter number of students (1-50): ");
            if (scanner.hasNextInt()) {
                n = scanner.nextInt();
                if (n >= 1 && n <= 50) {
                    break;
                }
            } else {
                scanner.next();
            }
            System.out.println("invalid");
        }

        int[] scores = new int[n];
        for (int i = 0; i < n; i++) {
            while (true) {
                System.out.print("Enter score for student " + (i + 1) + " (0-100): ");
                if (scanner.hasNextInt()) {
                    int score = scanner.nextInt();
                    if (score >= 0 && score <= 100) {
                        scores[i] = score;
                        break;
                    }
                } else {
                    scanner.next();
                }
                System.out.println("invalid");
            }
        }

        int sum = 0;
        int highest = scores[0];
        int lowest = scores[0];
        int passCount = 0;
        int failCount = 0;

        for (int i = 0; i < n; i++) {
            sum += scores[i];
            if (scores[i] > highest) {
                highest = scores[i];
            }
            if (scores[i] < lowest) {
                lowest = scores[i];
            }
            if (scores[i] >= 75) {
                passCount++;
            } else {
                failCount++;
            }
        }

        double average = (double) sum / n;

        System.out.printf("Average: %.2f\n", average);
        System.out.println("Highest score: " + highest);
        System.out.println("Lowest score: " + lowest);
        System.out.println("Passing scores: " + passCount);
        System.out.println("Failing scores: " + failCount);

        System.out.print("Student numbers with highest score: ");
        boolean first = true;
        for (int i = 0; i < n; i++) {
            if (scores[i] == highest) {
                if (!first) {
                    System.out.print(", ");
                }
                System.out.print((i + 1));
                first = false;
            }
        }
        System.out.println();
    }
}
