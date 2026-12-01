import java.util.Scanner;

public class EvenNumberFinder {
    public static void main(String[] args) {
        final int TOTAL_NUMBERS = 10;
        int[] numbers = new int[TOTAL_NUMBERS];
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter ten numbers: ");
        String inputLine = scanner.nextLine().trim();

        String[] tokens = inputLine.split("\\s+");

        if (tokens.length != TOTAL_NUMBERS || inputLine.isEmpty()) {
            System.out.println("Invalid input!");
            return;
        }

        for (int i = 0; i < TOTAL_NUMBERS; i++) {
            try {
                numbers[i] = Integer.parseInt(tokens[i]);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input!");
                return;
            }
        }

        System.out.print("Here is the list of Even number/s: ");
        boolean first = true;
        for (int i = 0; i < TOTAL_NUMBERS; i++) {
            if (numbers[i] % 2 == 0) {
                if (!first) {
                    System.out.print(" ");
                }
                System.out.print(numbers[i]);
                first = false;
            }
        }
        System.out.println();
        
        scanner.close();
    }
}
