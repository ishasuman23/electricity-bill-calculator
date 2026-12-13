# Electricity Bill Calculator (Java)

A beginner-friendly Java console application that calculates an electricity bill using **slab-wise (tiered) tariffs**, prints a clear breakdown and keeps a bill history file.
Uses only the Java standard library, so no external libraries are needed.

## Tariff used (easy to change in `BillCalculator.java`)
| Units consumed | Rate |
|----------------|------|
| First 100 units | Rs 3 per unit |
| Next 100 units (101-200) | Rs 5 per unit |
| Above 200 units | Rs 7 per unit |

Fixed charge: Rs 50 per month. Electricity duty: 5% on (energy charge + fixed charge).

## Features
- Slab-wise bill calculation with a full breakdown
- Bill history saved to `bill_history.txt` and viewable from the menu
- Input validation (negative units, non-numeric input)
- Separate test class with 9 checks, no libraries needed

## Concepts used
Methods and static members, constants, conditionals with `Math.min`, `Scanner`, `switch`, exception handling (`try/catch`, `IllegalArgumentException`), file I/O (append mode) and formatted output.

## Project structure
```
├── src/
│   ├── BillCalculator.java      # tariff logic and bill breakdown
│   ├── Main.java                # menu and file history
│   └── BillCalculatorTest.java  # tests
├── .gitignore
└── README.md
```

## How to run
Requires JDK 8 or higher.
```bash
mkdir out
javac -d out src/*.java
cd out
java Main
```

Run the tests:
```bash
java BillCalculatorTest
```

## Example
For **250 units**:

```
Units consumed : 250
Slab 1 (0-100)  : 100 x 3 =   300.00
Slab 2 (101-200): 100 x 5 =   500.00
Slab 3 (200+)   :  50 x 7 =   350.00
Energy charge   :  1150.00
Fixed charge    :    50.00
Duty (5%)      :    60.00
TOTAL BILL      : Rs 1260.00
```

## Ideas to extend
- Add separate tariffs for domestic and commercial users
- Add a peak/off-peak time-of-use tariff
- Store customers in a MySQL database with JDBC
- Build a Swing GUI
