import java.util.Scanner;

public class HighestValueDifference {
    public static void main(String[] args) {
        final int TOTAL_NUMBERS = 5;
        int[] numbers = new int[TOTAL_NUMBERS];
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.print("enter five numbers: ");
            String inputLine = scanner.nextLine().trim();

            String[] tokens = inputLine.split("\\s+");

            if (inputLine.isEmpty() || tokens.length != TOTAL_NUMBERS) {
                System.out.println("Invalid input!\n");
                continue; 
            }

            boolean isValid = true;
            for (int i = 0; i < TOTAL_NUMBERS; i++) {
                try {
                    numbers[i] = Integer.parseInt(tokens[i]);
                } catch (NumberFormatException e) {
                    isValid = false;
                    break; 
                }
            }

            if (!isValid) {
                System.out.println("Invalid input!\n");
                continue;
            }

            break;
        }

        int highest = numbers[0];
        for (int i = 1; i < TOTAL_NUMBERS; i++) {
            if (numbers[i] > highest) {
                highest = numbers[i];
            }
        }

        System.out.println("\nthe highest is: " + highest);

        System.out.println("\nthe difference from the highest are:\n");
        for (int i = 0; i < TOTAL_NUMBERS; i++) {
            int difference = highest - numbers[i];
            System.out.println(highest + " – " + numbers[i] + " = " + difference);
        }

        scanner.close();
    }
}
