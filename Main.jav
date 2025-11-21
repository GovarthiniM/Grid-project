import java.util.Random;
import java.util.Scanner;
public class Main {
    private static int generateEven(Random r) {
        int n = r.nextInt(10) + 1; // 1–10
        return n * 2;              // 2–20
    }
    private static void printHeader(int size) {
        System.out.print("   ");
        for (int i = 0; i < size; i++) {
            System.out.printf("%4s", String.format("%02d", i));
        }
        System.out.println();
    }
    private static void printLine(int size) {
        System.out.print("  +");
        for (int i = 0; i < size; i++) {
            System.out.print("----+");
        }
        System.out.println();
    }
    private static void printRow(int rowIndex, int[] row, Integer highlight) {
        System.out.printf("%02d |", rowIndex);
        for (int num : row) {
            if (highlight != null && num == highlight) {
                System.out.printf("%4s", "[" + String.format("%2d", num) + "]");
            } else {
                System.out.printf("%4s", " " + String.format("%2d", num) + " ");
            }
            System.out.print("|");
        }
        System.out.println();
    }
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random random = new Random();
        int n = 0;
        while (true) {
            System.out.print("Enter array size (for NxN array): ");
            String input = sc.nextLine();
            try {
                n = Integer.parseInt(input);
                if (n > 0) break;
                System.out.println("Please enter a positive number.");
            } catch (Exception e) {
                System.out.println("Invalid input. Try again.");
            }
        }
        int[][] grid = new int[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                grid[i][j] = generateEven(random);
            }
        }
        System.out.println("\nGenerated 2D array:");
        printHeader(n);
        printLine(n);
        for (int i = 0; i < n; i++) {
            printRow(i, grid[i], null);
            printLine(n);
        }
        Integer highlightValue = null;
        while (true) {
            System.out.print("\nEnter a number to highlight (even number 2-20): ");
            String input = sc.nextLine();
            try {
                int x = Integer.parseInt(input);
                if (x >= 2 && x <= 20 && x % 2 == 0) {
                    highlightValue = x;
                    break;
                }
                System.out.println("Please enter a valid even number between 2 and 20.");
            } catch (Exception e) {
                System.out.println("Invalid input. Try again.");
            }
        }
        System.out.println("\nArray with " + highlightValue + " highlighted:");
        printHeader(n);
        printLine(n);
        int count = 0;
        for (int i = 0; i < n; i++) {
            for (int value : grid[i]) {
                if (value == highlightValue) count++;
            }
            printRow(i, grid[i], highlightValue);
            printLine(n);
        }
        System.out.println("\nNumber " + highlightValue + " appeared " + count + " time(s)");
        sc.close();
    }
}
