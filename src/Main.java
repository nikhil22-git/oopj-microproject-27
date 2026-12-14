/**
 * Main.java - Driver for Statement 27 (Rectangle Operations)
 * Creates several rectangles and compares them using the methods of Rectangle.
 */
public class Main {

    // Helper: compares two rectangles using all three methods and prints the result
    static void compare(String nameA, Rectangle a, String nameB, Rectangle b) {
        System.out.println("Comparing " + nameA + " " + a + "  with  " + nameB + " " + b);
        System.out.println("  Equal area?      " + a.hasEqualArea(b));
        System.out.println("  Identical size?  " + a.isIdentical(b));
        Rectangle bigger = a.larger(b);
        // '==' checks which object was returned (same reference)
        String who = (bigger == a) ? nameA : nameB;
        System.out.println("  Larger one:      " + who + " " + bigger);
        System.out.println();
    }

    public static void main(String[] args) {
        System.out.println("=== Rectangle Operations (Statement 27) ===\n");

        // Several rectangles
        Rectangle r1 = new Rectangle(4, 6);    // area 24
        Rectangle r2 = new Rectangle(3, 8);    // area 24 (same area as r1, different sides)
        Rectangle r3 = new Rectangle(4, 6);    // identical to r1
        Rectangle r4 = new Rectangle(10, 5);   // area 50 (largest)
        Rectangle r5 = new Rectangle(6, 4);    // rotated r1: equal area, not identical

        System.out.println("--- Rectangles created ---");
        System.out.println("r1 = " + r1);
        System.out.println("r2 = " + r2);
        System.out.println("r3 = " + r3);
        System.out.println("r4 = " + r4);
        System.out.println("r5 = " + r5);
        System.out.println();

        System.out.println("--- Test 1: same area, different sides ---");
        compare("r1", r1, "r2", r2);

        System.out.println("--- Test 2: identical rectangles ---");
        compare("r1", r1, "r3", r3);

        System.out.println("--- Test 3: clearly different sizes ---");
        compare("r1", r1, "r4", r4);

        System.out.println("--- Test 4: rotated rectangle (4x6 vs 6x4) ---");
        compare("r1", r1, "r5", r5);

        // Chain: find the largest among all rectangles using larger() repeatedly
        System.out.println("--- Test 5: largest among all five ---");
        Rectangle[] all = {r1, r2, r3, r4, r5};
        Rectangle biggest = all[0];
        for (int i = 1; i < all.length; i++) {
            biggest = biggest.larger(all[i]);
        }
        System.out.println("Largest rectangle overall: " + biggest);
        System.out.println();

        // ---------- Edge / error cases ----------
        System.out.println("--- Edge case 1: comparing with null ---");
        System.out.println("r1.hasEqualArea(null) = " + r1.hasEqualArea(null));
        System.out.println("r1.isIdentical(null)  = " + r1.isIdentical(null));
        System.out.println("r1.larger(null)       = " + r1.larger(null));
        System.out.println();

        System.out.println("--- Edge case 2: invalid dimensions ---");
        try {
            Rectangle bad = new Rectangle(-3, 5);
            System.out.println("Created: " + bad);
        } catch (IllegalArgumentException e) {
            System.out.println("Error caught: " + e.getMessage());
        }
        System.out.println();

        System.out.println("--- Edge case 3: equal areas, larger() returns the first one ---");
        System.out.println("r1.larger(r2) is r1? " + (r1.larger(r2) == r1));
    }
}
