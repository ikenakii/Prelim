import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("      SELECT PRORAMI YOU WANT TO RUN     ");
            System.out.println("==========================================");
            System.out.println("1.  Program 1: Exam Score Statistics");
            System.out.println("2.  Program 2: Store Stock Reorder Report");
            System.out.println("3.  Program 3: Branch Sales Matrix");
            System.out.println("4.  Program 4: Classroom Seat Booking");
            System.out.println("5.  Program 5: Temperature Monitoring");
            System.out.println("6.  Program 6: Shopping Cart and Checkout");
            System.out.println("7.  Program 7: Warehouse Stock Transfers");
            System.out.println("8.  Program 8: Student Performance Analyzer");
            System.out.println("9.  Program 9: Consecutive Theater Reservations");
            System.out.println("10. Program 10: Weekly Inventory and Lost Sales");
            System.out.println("0.  Exit");
            

            int choice = readIntInRange(sc, "Select a program to run (0 to 10): ", 0, 10);
            if (choice == 0) {
                System.out.println("Exiting application. Goodbye!");
                break;
            }

            System.out.println();
            switch (choice) {
                case 1: runProgram1(sc); break;
                case 2: runProgram2(sc); break;
                case 3: runProgram3(sc); break;
                case 4: runProgram4(sc); break;
                case 5: runProgram5(sc); break;
                case 6: runProgram6(sc); break;
                case 7: runProgram7(sc); break;
                case 8: runProgram8(sc); break;
                case 9: runProgram9(sc); break;
                case 10: runProgram10(sc); break;
            }
        }
        sc.close();
    }

    public static int readIntInRange(Scanner sc, String prompt, int min, int max) {
        int value;
        while (true) {
            System.out.print(prompt);
            if (sc.hasNextInt()) {
                value = sc.nextInt();
                if (value >= min && value <= max) {
                    return value;
                }
                System.out.println("Invalid input. Enter a value from " + min + " to " + max + ".");
            } else {
                System.out.println("Invalid input. Please enter a whole number.");
                sc.next();
            }
        }
    }

    public static void runProgram1(Scanner sc) {
        System.out.println("--- Program 1: Exam Score Statistics ---");
        int n = readIntInRange(sc, "Enter number of students (1 to 50): ", 1, 50);
        int[] scores = new int[n];

        for (int i = 0; i < n; i++) {
            scores[i] = readIntInRange(sc, "Enter score for Student " + (i + 1) + " (0 to 100): ", 0, 100);
        }

        int sum = 0, highest = scores[0], lowest = scores[0], pass = 0, fail = 0;
        for (int i = 0; i < n; i++) {
            sum += scores[i];
            if (scores[i] > highest) highest = scores[i];
            if (scores[i] < lowest) lowest = scores[i];
            if (scores[i] >= 75) pass++;
            else fail++;
        }

        System.out.printf("\nAverage Score : %.2f%n", (double) sum / n);
        System.out.println("Highest Score : " + highest);
        System.out.println("Lowest Score  : " + lowest);
        System.out.println("Passing (>=75): " + pass);
        System.out.println("Failing (<75) : " + fail);
        System.out.print("Highest Score Student(s): ");
        boolean first = true;
        for (int i = 0; i < n; i++) {
            if (scores[i] == highest) {
                if (!first) System.out.print(", ");
                System.out.print("Student " + (i + 1));
                first = false;
            }
        }
        System.out.println();
    }

    public static void runProgram2(Scanner sc) {
        System.out.println("--- Program 2: Store Stock Reorder Report ---");
        String[] names = {"Notebook", "Pen", "Folder", "USB"};
        int[] reorder = {5, 10, 5, 2};
        int[] target = {20, 30, 20, 10};
        int[] stock = new int[4];

        for (int i = 0; i < 4; i++) {
            stock[i] = readIntInRange(sc, "Enter stock for " + names[i] + " (0 to 10000): ", 0, 10000);
        }

        int totalStock = 0, totalOrder = 0;
        System.out.printf("\n%-10s %-8s %-8s %-8s %-10s %-15s%n",
                "Product", "Stock", "Reorder", "Target", "Status", "Suggested Order");
        for (int i = 0; i < 4; i++) {
            totalStock += stock[i];
            String status = "OK";
            int suggested = 0;
            if (stock[i] <= reorder[i]) {
                status = "REORDER";
                suggested = target[i] - stock[i];
                totalOrder += suggested;
            }
            System.out.printf("%-10s %-8d %-8d %-8d %-10s %-15d%n",
                    names[i], stock[i], reorder[i], target[i], status, suggested);
        }
        System.out.println("Total Units in Stock  : " + totalStock);
        System.out.println("Total Suggested Order : " + totalOrder);
    }

    public static void runProgram3(Scanner sc) {
        System.out.println("--- Program 3: Branch Sales Matrix ---");
        int[][] sales = new int[3][5];

        for (int b = 0; b < 3; b++) {
            System.out.println("Branch " + (b + 1) + ":");
            for (int d = 0; d < 5; d++) {
                sales[b][d] = readIntInRange(sc, "  Day " + (d + 1) + " sales (0 to 1000000): ", 0, 1000000);
            }
        }

        int[] branchTotals = new int[3];
        int[] dayTotals = new int[5];
        int grandTotal = 0;
        int maxBranch = 0;

        for (int b = 0; b < 3; b++) {
            for (int d = 0; d < 5; d++) {
                branchTotals[b] += sales[b][d];
                dayTotals[d] += sales[b][d];
                grandTotal += sales[b][d];
            }
            if (b == 0 || branchTotals[b] > maxBranch) {
                maxBranch = branchTotals[b];
            }
        }

        System.out.println("\nBranch Totals:");
        for (int b = 0; b < 3; b++) {
            System.out.println("  Branch " + (b + 1) + ": PHP " + branchTotals[b]);
        }
        System.out.println("Day Totals:");
        for (int d = 0; d < 5; d++) {
            System.out.println("  Day " + (d + 1) + ": PHP " + dayTotals[d]);
        }
        System.out.println("Grand Total: PHP " + grandTotal);
        System.out.print("Highest Branch Total (PHP " + maxBranch + "): ");
        boolean first = true;
        for (int b = 0; b < 3; b++) {
            if (branchTotals[b] == maxBranch) {
                if (!first) System.out.print(", ");
                System.out.print("Branch " + (b + 1));
                first = false;
            }
        }
        System.out.println();
    }
    public static void runProgram4(Scanner sc) {
        System.out.println("--- Program 4: Classroom Seat Booking ---");
        int[][] seats = new int[4][5];

        while (true) {
            printSeatMatrix(seats);
            System.out.println("1. Book Seat | 2. Cancel Seat | 3. Display Matrix | 4. Exit Program 4");
            int op = readIntInRange(sc, "Choose operation (1 to 4): ", 1, 4);

            if (op == 4) break;
            if (op == 3) continue;

            int row = readIntInRange(sc, "Enter row (1 to 4): ", 1, 4) - 1;
            int col = readIntInRange(sc, "Enter column (1 to 5): ", 1, 5) - 1;

            if (op == 1) {
                if (seats[row][col] == 1) {
                    System.out.println("Error: Seat is already occupied.");
                } else {
                    seats[row][col] = 1;
                    System.out.println("Seat booked successfully.");
                }
            } else if (op == 2) {
                if (seats[row][col] == 0) {
                    System.out.println("Error: Seat is already empty.");
                } else {
                    seats[row][col] = 0;
                    System.out.println("Reservation cancelled.");
                }
            }
        }
    }

    private static void printSeatMatrix(int[][] seats) {
        int available = 0;
        System.out.println("\nSeat Map (0 = Available, 1 = Booked):");
        for (int r = 0; r < 4; r++) {
            System.out.print("Row " + (r + 1) + ": ");
            for (int c = 0; c < 5; c++) {
                System.out.print(seats[r][c] + " ");
                if (seats[r][c] == 0) available++;
            }
            System.out.println();
        }
        System.out.println("Available Seats: " + available);
    }

    public static void runProgram5(Scanner sc) {
        System.out.println("--- Program 5: Temperature Monitoring ---");
        int[][] temps = new int[3][4];

        for (int s = 0; s < 3; s++) {
            System.out.println("Sensor " + (s + 1) + ":");
            for (int p = 0; p < 4; p++) {
                temps[s][p] = readIntInRange(sc, "  Period " + (p + 1) + " (-20 to 60 C): ", -20, 60);
            }
        }

        int maxTemp = temps[0][0];
        System.out.println("\nSensor Averages:");
        for (int s = 0; s < 3; s++) {
            int sum = 0;
            for (int p = 0; p < 4; p++) {
                sum += temps[s][p];
                if (temps[s][p] > maxTemp) maxTemp = temps[s][p];
            }
            System.out.printf("  Sensor %d Average: %.2f C%n", (s + 1), (double) sum / 4);
        }

        System.out.println("High Temperature Alerts (> 35 C):");
        boolean anyAlert = false;
        for (int s = 0; s < 3; s++) {
            for (int p = 0; p < 4; p++) {
                if (temps[s][p] > 35) {
                    System.out.println("  Sensor " + (s + 1) + ", Period " + (p + 1) + ": " + temps[s][p] + " C");
                    anyAlert = true;
                }
            }
        }
        if (!anyAlert) System.out.println("  None.");

        System.out.print("Maximum Temperature (" + maxTemp + " C) recorded at: ");
        boolean first = true;
        for (int s = 0; s < 3; s++) {
            for (int p = 0; p < 4; p++) {
                if (temps[s][p] == maxTemp) {
                    if (!first) System.out.print(", ");
                    System.out.print("Sensor " + (s + 1) + " Period " + (p + 1));
                    first = false;
                }
            }
        }
        System.out.println();
    }

    public static void runProgram6(Scanner sc) {
        System.out.println("--- Program 6: Shopping Cart and Checkout ---");
        String[] names = {"USB", "Notebook", "Pen", "Folder"};
        int[] prices = {350, 200, 20, 15};
        int[] stock = {10, 10, 20, 20};
        int[] cart = new int[4];

        while (true) {
            System.out.println("\n1. Add Item | 2. Remove Quantity | 3. View Cart | 4. Pay | 5. Cancel");
            int op = readIntInRange(sc, "Choose action (1 to 5): ", 1, 5);

            if (op == 1) {
                for (int i = 0; i < 4; i++) {
                    System.out.println((i + 1) + ". " + names[i] + " - PHP " + prices[i] + " (Stock: " + stock[i] + ")");
                }
                int idx = readIntInRange(sc, "Select product (1 to 4): ", 1, 4) - 1;
                int maxAdd = stock[idx] - cart[idx];
                if (maxAdd <= 0) {
                    System.out.println("No remaining stock available for " + names[idx] + ".");
                    continue;
                }
                int qty = readIntInRange(sc, "Enter quantity to add (1 to " + maxAdd + "): ", 1, maxAdd);
                cart[idx] += qty;
                System.out.println("Added " + qty + " " + names[idx] + "(s) to cart.");
            } else if (op == 2) {
                int idx = readIntInRange(sc, "Select product to remove (1=USB, 2=Notebook, 3=Pen, 4=Folder): ", 1, 4) - 1;
                if (cart[idx] == 0) {
                    System.out.println("Item is not in your cart.");
                    continue;
                }
                int qty = readIntInRange(sc, "Enter quantity to remove (1 to " + cart[idx] + "): ", 1, cart[idx]);
                cart[idx] -= qty;
                System.out.println("Removed " + qty + " " + names[idx] + "(s).");
            } else if (op == 3) {
                int sub = 0;
                System.out.println("\n--- Current Cart ---");
                for (int i = 0; i < 4; i++) {
                    if (cart[i] > 0) {
                        int line = cart[i] * prices[i];
                        sub += line;
                        System.out.println(names[i] + " x" + cart[i] + " = PHP " + line);
                    }
                }
                System.out.println("Subtotal: PHP " + sub);
            } else if (op == 4) {
                int subtotalPesos = 0;
                for (int i = 0; i < 4; i++) subtotalPesos += cart[i] * prices[i];

                if (subtotalPesos == 0) {
                    System.out.println("Cart is empty. Cannot checkout.");
                    continue;
                }

                long subtotalCentavos = subtotalPesos * 100L;
                long discountCentavos = 0;
                if (subtotalPesos >= 1000) {
                    discountCentavos = (subtotalCentavos * 10 + 50) / 100;
                }
                long finalCentavos = subtotalCentavos - discountCentavos;

                System.out.printf("Subtotal : PHP %.2f%n", subtotalCentavos / 100.0);
                System.out.printf("Discount : PHP %.2f%n", discountCentavos / 100.0);
                System.out.printf("Total Due: PHP %.2f%n", finalCentavos / 100.0);

                int cashPesos = readIntInRange(sc, "Enter cash payment in whole pesos: ", 0, 10000000);
                long cashCentavos = cashPesos * 100L;

                if (cashCentavos < finalCentavos) {
                    System.out.println("Insufficient payment. Cart and stock remain unchanged.");
                } else {
                    for (int i = 0; i < 4; i++) stock[i] -= cart[i];
                    long changeCentavos = cashCentavos - finalCentavos;
                    System.out.println("\n=== RECEIPT ===");
                    for (int i = 0; i < 4; i++) {
                        if (cart[i] > 0) {
                            System.out.printf("%-10s x%-3d PHP %.2f%n", names[i], cart[i], (double) cart[i] * prices[i]);
                        }
                    }
                    System.out.printf("Subtotal : PHP %.2f%n", subtotalCentavos / 100.0);
                    System.out.printf("Discount : PHP %.2f%n", discountCentavos / 100.0);
                    System.out.printf("Total    : PHP %.2f%n", finalCentavos / 100.0);
                    System.out.printf("Cash     : PHP %.2f%n", cashCentavos / 100.0);
                    System.out.printf("Change   : PHP %.2f%n", changeCentavos / 100.0);
                    System.out.println("Sale complete!");
                    break;
                }
            } else if (op == 5) {
                System.out.println("Sale cancelled. Stock unchanged.");
                break;
            }
        }
    }
    public static void runProgram7(Scanner sc) {
        System.out.println("--- Program 7: Warehouse Stock Transfers ---");
        int[][] stock = {
            {20, 30, 40, 50},
            {15, 25, 35, 45},
            {10, 20, 30, 40}
        };
        int[][] history = new int[50][4];
        int historyCount = 0;

        printWarehouseStock(stock);

        while (true) {
            System.out.println("\n1. Transfer Stock | 2. Display Stock | 3. Show History | 4. Exit Program 7");
            int op = readIntInRange(sc, "Choose operation (1 to 4): ", 1, 4);

            if (op == 4) break;
            if (op == 2) {
                printWarehouseStock(stock);
                continue;
            }
            if (op == 3) {
                System.out.println("\n--- Transfer Audit History (" + historyCount + "/50) ---");
                if (historyCount == 0) System.out.println("No transfers recorded.");
                for (int i = 0; i < historyCount; i++) {
                    System.out.printf("%d. Warehouse %d -> Warehouse %d | Product %d | Qty: %d%n",
                            (i + 1), history[i][0], history[i][1], history[i][2], history[i][3]);
                }
                continue;
            }

            if (historyCount >= 50) {
                System.out.println("Error: History log is full (50/50). Transfer rejected.");
                continue;
            }

            int src = readIntInRange(sc, "Source warehouse (1 to 3): ", 1, 3);
            int dst = readIntInRange(sc, "Destination warehouse (1 to 3): ", 1, 3);
            if (src == dst) {
                System.out.println("Error: Source and destination warehouses must be different.");
                continue;
            }

            int prod = readIntInRange(sc, "Product number (1 to 4): ", 1, 4);
            int qty = readIntInRange(sc, "Quantity to transfer (1 to 1000): ", 1, 1000);

            int sIdx = src - 1, dIdx = dst - 1, pIdx = prod - 1;
            if (qty > stock[sIdx][pIdx]) {
                System.out.println("Error: Insufficient source stock (Available: " + stock[sIdx][pIdx] + ").");
            } else if (stock[dIdx][pIdx] + qty > 1000) {
                System.out.println("Error: Exceeds destination warehouse capacity of 1000.");
            } else {
                stock[sIdx][pIdx] -= qty;
                stock[dIdx][pIdx] += qty;
                history[historyCount][0] = src;
                history[historyCount][1] = dst;
                history[historyCount][2] = prod;
                history[historyCount][3] = qty;
                historyCount++;
                System.out.println("Transfer completed and recorded.");
                printWarehouseStock(stock);
            }
        }
    }

    private static void printWarehouseStock(int[][] stock) {
        int[] prodTotals = new int[4];
        System.out.println("\nWarehouse Stock Matrix:");
        for (int w = 0; w < 3; w++) {
            System.out.print("Warehouse " + (w + 1) + ": ");
            for (int p = 0; p < 4; p++) {
                System.out.printf("%5d", stock[w][p]);
                prodTotals[p] += stock[w][p];
            }
            System.out.println();
        }
        System.out.print("Prod Totals: ");
        for (int p = 0; p < 4; p++) System.out.printf("%5d", prodTotals[p]);
        System.out.println();
    }

    public static void runProgram8(Scanner sc) {
        System.out.println("--- Program 8: Student Performance Analyzer ---");
        int n = readIntInRange(sc, "Enter number of students (2 to 10): ", 2, 10);
        int[][] marks = new int[n][4];
        double[] average = new double[n];
        boolean[] qualified = new boolean[n];
        int[] order = new int[n];

        for (int i = 0; i < n; i++) {
            order[i] = i;
            System.out.println("Student " + (i + 1) + ":");
            int sum = 0;
            boolean allAtLeast60 = true;
            for (int s = 0; s < 4; s++) {
                marks[i][s] = readIntInRange(sc, "  Subject " + (s + 1) + " (0 to 100): ", 0, 100);
                sum += marks[i][s];
                if (marks[i][s] < 60) allAtLeast60 = false;
            }
            average[i] = sum / 4.0;
            qualified[i] = (average[i] >= 75.0 && allAtLeast60);
        }

        double[] subjAvg = new double[4];
        double minSubjAvg = 101.0;
        for (int s = 0; s < 4; s++) {
            int sum = 0;
            for (int i = 0; i < n; i++) sum += marks[i][s];
            subjAvg[s] = (double) sum / n;
            if (subjAvg[s] < minSubjAvg) minSubjAvg = subjAvg[s];
        }

        for (int i = 0; i < n - 1; i++) {
            int maxIdx = i;
            for (int j = i + 1; j < n; j++) {
                if (average[order[j]] > average[order[maxIdx]]) {
                    maxIdx = j;
                }
            }
            int temp = order[i];
            order[i] = order[maxIdx];
            order[maxIdx] = temp;
        }

        System.out.println("\n--- Ranked Student Performance ---");
        int currentRank = 1;
        for (int i = 0; i < n; i++) {
            if (i > 0 && average[order[i]] < average[order[i - 1]]) {
                currentRank = i + 1;
            }
            int stIdx = order[i];
            System.out.printf("Rank %d: Student %d | Avg: %.2f | Status: %s%n",
                    currentRank, (stIdx + 1), average[stIdx],
                    qualified[stIdx] ? "Qualified" : "Not Qualified");
        }

        System.out.println("\nSubject Averages:");
        for (int s = 0; s < 4; s++) {
            System.out.printf("  Subject %d: %.2f%n", (s + 1), subjAvg[s]);
        }
        System.out.print("Lowest Average Subject(s): ");
        boolean first = true;
        for (int s = 0; s < 4; s++) {
            if (Math.abs(subjAvg[s] - minSubjAvg) < 1e-9) {
                if (!first) System.out.print(", ");
                System.out.print("Subject " + (s + 1));
                first = false;
            }
        }
        System.out.println();
    }
    public static void runProgram9(Scanner sc) {
        System.out.println("--- Program 9: Consecutive Theater Reservations ---");
        int[][] seats = new int[5][8];
        int nextBookingId = 1;

        while (true) {
            printTheater(seats);
            System.out.println("1. Book Group | 2. Cancel by Booking ID | 3. Display Seats | 4. Exit Program 9");
            int op = readIntInRange(sc, "Choose operation (1 to 4): ", 1, 4);

            if (op == 4) break;
            if (op == 3) continue;

            if (op == 1) {
                int groupSize = readIntInRange(sc, "Enter group size (1 to 8): ", 1, 8);
                boolean booked = false;

                for (int r = 0; r < 5 && !booked; r++) {
                    int consecutive = 0;
                    for (int c = 0; c < 8; c++) {
                        if (seats[r][c] == 0) {
                            consecutive++;
                            if (consecutive == groupSize) {
                                int startCol = c - groupSize + 1;
                                for (int k = startCol; k <= c; k++) {
                                    seats[r][k] = nextBookingId;
                                }
                                System.out.println("Booked " + groupSize + " seats in Row " + (r + 1) +
                                        " with Booking ID: " + nextBookingId);
                                nextBookingId++;
                                booked = true;
                                break;
                            }
                        } else {
                            consecutive = 0;
                        }
                    }
                }
                if (!booked) {
                    System.out.println("No contiguous block of " + groupSize + " seats available.");
                }
            } else if (op == 2) {
                int cancelId = readIntInRange(sc, "Enter Booking ID to cancel: ", 1, 100000);
                int cleared = 0;
                for (int r = 0; r < 5; r++) {
                    for (int c = 0; c < 8; c++) {
                        if (seats[r][c] == cancelId) {
                            seats[r][c] = 0;
                            cleared++;
                        }
                    }
                }
                if (cleared == 0) {
                    System.out.println("Error: Booking ID " + cancelId + " not found or already cancelled.");
                } else {
                    System.out.println("Cancelled Booking ID " + cancelId + " (" + cleared + " seats freed).");
                }
            }
        }
    }

    private static void printTheater(int[][] seats) {
        int available = 0;
        System.out.println("\nTheater Map (0 = Available, >0 = Booking ID):");
        for (int r = 0; r < 5; r++) {
            System.out.print("Row " + (r + 1) + ": ");
            for (int c = 0; c < 8; c++) {
                System.out.printf("%3d", seats[r][c]);
                if (seats[r][c] == 0) available++;
            }
            System.out.println();
        }
        System.out.println("Available Seats: " + available);
    }

    public static void runProgram10(Scanner sc) {
        System.out.println("--- Program 10: Weekly Inventory and Lost Sales ---");
        int[] opening = {10, 15, 20};
        int[] stock = {10, 15, 20};
        int[] reorder = {5, 5, 5};
        int[] price = {100, 50, 25};

        int[][] received = new int[3][7];
        int[][] demand = new int[3][7];
        int[][] sold = new int[3][7];
        int[][] lost = new int[3][7];
        int[][] closing = new int[3][7];

        for (int d = 0; d < 7; d++) {
            System.out.println("\n--- Day " + (d + 1) + " ---");
            for (int p = 0; p < 3; p++) {
                received[p][d] = readIntInRange(sc, "Product " + (p + 1) + " delivery (0 to 1000): ", 0, 1000);
                demand[p][d] = readIntInRange(sc, "Product " + (p + 1) + " demand (0 to 1000): ", 0, 1000);

                int available = stock[p] + received[p][d];
                int actualSold = Math.min(demand[p][d], available);
                sold[p][d] = actualSold;
                lost[p][d] = demand[p][d] - actualSold;
                closing[p][d] = available - actualSold;
                stock[p] = closing[p][d];
            }
        }

        int[] dayRevenue = new int[7];
        int maxDayRev = 0;

        System.out.println("\n=== WEEKLY PRODUCT SUMMARY ===");
        for (int p = 0; p < 3; p++) {
            int totRec = 0, totSold = 0, totLost = 0;
            for (int d = 0; d < 7; d++) {
                totRec += received[p][d];
                totSold += sold[p][d];
                totLost += lost[p][d];
                dayRevenue[d] += sold[p][d] * price[p];
            }
            int rev = totSold * price[p];
            boolean verified = (opening[p] + totRec - totSold == stock[p]);
            String alert = (stock[p] <= reorder[p]) ? "LOW STOCK ALERT" : "OK";

            System.out.printf("Product %d | Sold: %d | Lost: %d | Revenue: PHP %d | Final Stock: %d (%s) | Balance Verified: %b%n",
                    (p + 1), totSold, totLost, rev, stock[p], alert, verified);
        }

        System.out.println("\n=== DAILY REVENUE ===");
        for (int d = 0; d < 7; d++) {
            System.out.println("Day " + (d + 1) + ": PHP " + dayRevenue[d]);
            if (d == 0 || dayRevenue[d] > maxDayRev) {
                maxDayRev = dayRevenue[d];
            }
        }

        System.out.print("Highest Revenue Day(s) (PHP " + maxDayRev + "): ");
        boolean first = true;
        for (int d = 0; d < 7; d++) {
            if (dayRevenue[d] == maxDayRev) {
                if (!first) System.out.print(", ");
                System.out.print("Day " + (d + 1));
                first = false;
            }
        }
        System.out.println();
    }
}
