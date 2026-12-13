/**
 * Calculates an electricity bill using slab-wise (tiered) tariffs.
 *
 * Slabs:   first 100 units   -> Rs 3 per unit
 *          next 100 units    -> Rs 5 per unit
 *          above 200 units   -> Rs 7 per unit
 * Fixed charge: Rs 50 per month
 * Electricity duty: 5% on (energy charge + fixed charge)
 */
public class BillCalculator {
    public static final double RATE_SLAB1 = 3.0;
    public static final double RATE_SLAB2 = 5.0;
    public static final double RATE_SLAB3 = 7.0;
    public static final double FIXED_CHARGE = 50.0;
    public static final double DUTY_PERCENT = 5.0;

    /** Energy charge only, calculated slab by slab. */
    public static double energyCharge(int units) {
        if (units < 0) throw new IllegalArgumentException("Units cannot be negative");
        double charge = 0;
        int remaining = units;

        int slab1 = Math.min(remaining, 100);
        charge += slab1 * RATE_SLAB1;
        remaining -= slab1;

        int slab2 = Math.min(remaining, 100);
        charge += slab2 * RATE_SLAB2;
        remaining -= slab2;

        charge += remaining * RATE_SLAB3;
        return charge;
    }

    public static double duty(int units) {
        return (energyCharge(units) + FIXED_CHARGE) * DUTY_PERCENT / 100.0;
    }

    public static double totalBill(int units) {
        return energyCharge(units) + FIXED_CHARGE + duty(units);
    }

    /** Printable bill breakdown. */
    public static String breakdown(int units) {
        StringBuilder sb = new StringBuilder();
        int rem = units;
        int s1 = Math.min(rem, 100); rem -= s1;
        int s2 = Math.min(rem, 100); rem -= s2;
        int s3 = rem;
        sb.append(String.format("%nUnits consumed : %d%n", units));
        sb.append(String.format("Slab 1 (0-100)  : %3d x %.0f = %8.2f%n", s1, RATE_SLAB1, s1 * RATE_SLAB1));
        sb.append(String.format("Slab 2 (101-200): %3d x %.0f = %8.2f%n", s2, RATE_SLAB2, s2 * RATE_SLAB2));
        sb.append(String.format("Slab 3 (200+)   : %3d x %.0f = %8.2f%n", s3, RATE_SLAB3, s3 * RATE_SLAB3));
        sb.append(String.format("Energy charge   : %8.2f%n", energyCharge(units)));
        sb.append(String.format("Fixed charge    : %8.2f%n", FIXED_CHARGE));
        sb.append(String.format("Duty (%.0f%%)      : %8.2f%n", DUTY_PERCENT, duty(units)));
        sb.append(String.format("TOTAL BILL      : Rs %.2f%n", totalBill(units)));
        return sb.toString();
    }
}
