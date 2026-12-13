/** Simple tests with no libraries. Run: java BillCalculatorTest */
public class BillCalculatorTest {
    private static int passed = 0, failed = 0;

    private static void check(String name, double actual, double expected) {
        if (Math.abs(actual - expected) < 0.001) {
            passed++;
            System.out.println("PASS  " + name);
        } else {
            failed++;
            System.out.println("FAIL  " + name + " expected " + expected + " got " + actual);
        }
    }

    public static void main(String[] args) {
        check("0 units energy",       BillCalculator.energyCharge(0),   0);
        check("50 units energy",      BillCalculator.energyCharge(50),  150);
        check("100 units energy",     BillCalculator.energyCharge(100), 300);
        check("150 units energy",     BillCalculator.energyCharge(150), 550);
        check("200 units energy",     BillCalculator.energyCharge(200), 800);
        check("250 units energy",     BillCalculator.energyCharge(250), 1150);
        check("250 units total",      BillCalculator.totalBill(250),    1260);
        check("0 units total (fixed+duty)", BillCalculator.totalBill(0), 52.5);

        try {
            BillCalculator.energyCharge(-5);
            failed++;
            System.out.println("FAIL  negative units should throw");
        } catch (IllegalArgumentException e) {
            passed++;
            System.out.println("PASS  negative units rejected");
        }
        System.out.println("\n" + passed + " passed, " + failed + " failed");
        if (failed > 0) System.exit(1);
    }
}
