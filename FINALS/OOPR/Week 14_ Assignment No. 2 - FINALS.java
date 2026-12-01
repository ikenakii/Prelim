import java.util.Scanner;

public class NumberOccurrenceCounter {
    public static void main(String[] args) {
        final int ROWS = 2;
        final int COLS = 6;
        final int TOTAL_NUMBERS = ROWS * COLS;
        
        int[][] numbersMatrix = new int[ROWS][COLS];
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("Enter 12 numbers:");
            
            String line1 = scanner.nextLine().trim();
            String line2 = scanner.nextLine().trim();
            
            String combinedInput = line1 + " " + line2;
            String[] tokens = combinedInput.trim().split("\\s+");

            if (tokens.length != TOTAL_NUMBERS || line1.isEmpty() || line2.isEmpty()) {
                System.out.println("Invalid input! Please enter exactly 12 numbers across two lines.\n");
                continue;
            }

            boolean isValid = true;
            int tokenIndex = 0;
            
            for (int r = 0; r < ROWS; r++) {
                for (int c = 0; c < COLS; c++) {
                    try {
                        numbersMatrix[r][c] = Integer.parseInt(tokens[tokenIndex++]);
                    } catch (NumberFormatException e) {
                        isValid = false;
                        break;
                    }
                }
                if (!isValid) break;
            }

            if (!isValid) {
                System.out.println("Invalid input! Please enter whole numbers only.\n");
                continue;
            }

            break;
        }

        int searchNumber = 0;
        
        while (true) {
            System.out.print("Enter a number to search: ");
            String searchInput = scanner.nextLine().trim();
            
            try {
                searchNumber = Integer.parseInt(searchInput);
                break; 
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter a single valid whole number.\n");
            }
        }

        int occurrenceCount = 0;
        for (int r = 0; r < ROWS; r++) {
            for (int c = 0; c < COLS; c++) {
                if (numbersMatrix[r][c] == searchNumber) {
                    occurrenceCount++;
                }
            }
        }

        System.out.println("Occurrence/s: " + occurrenceCount);
        
        scanner.close();
    }
}
