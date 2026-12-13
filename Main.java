import java.io.*;
import java.util.Scanner;

/** Menu-driven Electricity Bill Calculator. Run: java Main */
public class Main {
    private static final String HISTORY_FILE = "bill_history.txt";
    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n===== ELECTRICITY BILL CALCULATOR =====");
            System.out.println("1. Calculate bill");
            System.out.println("2. View bill history");
            System.out.println("3. Show tariff rates");
            System.out.println("4. Exit");
            int choice = readInt("Enter choice (1-4): ");

            switch (choice) {
                case 1:
                    System.out.print("Customer name: ");
                    String name = sc.nextLine().trim();
                    int units = readInt("Units consumed (kWh): ");
                    if (units < 0) {
                        System.out.println("Units cannot be negative.");
                        break;
                    }
                    System.out.println(BillCalculator.breakdown(units));
                    saveBill(name, units, BillCalculator.totalBill(units));
                    break;
                case 2:
                    showHistory();
                    break;
                case 3:
                    System.out.println("\nFirst 100 units : Rs 3 per unit");
                    System.out.println("Next 100 units  : Rs 5 per unit");
                    System.out.println("Above 200 units : Rs 7 per unit");
                    System.out.println("Fixed charge    : Rs 50, Duty: 5%");
                    break;
                case 4:
                    System.out.println("Goodbye!");
                    return;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }

    private static void saveBill(String name, int units, double total) {
        try (PrintWriter out = new PrintWriter(new FileWriter(HISTORY_FILE, true))) {
            out.printf("%s | %d units | Rs %.2f%n", name, units, total);
        } catch (IOException e) {
            System.out.println("Could not save history: " + e.getMessage());
        }
    }

    private static void showHistory() {
        File f = new File(HISTORY_FILE);
        if (!f.exists()) {
            System.out.println("No bills saved yet.");
            return;
        }
        System.out.println("\n--- Bill history ---");
        try (BufferedReader in = new BufferedReader(new FileReader(f))) {
            String line;
            while ((line = in.readLine()) != null) System.out.println(line);
        } catch (IOException e) {
            System.out.println("Could not read history: " + e.getMessage());
        }
    }

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid whole number.");
            }
        }
    }
}
