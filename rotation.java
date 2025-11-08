import java.util.Scanner;

/**
 * rotation.java
 *
 * Simple program to rotate the digits of a number by k positions.
 * Behavior:
 * - Reads a number (may be negative) as input and an integer k (rotation
 * count).
 * - Performs a right rotation by k (if k positive). Negative k does left
 * rotation.
 * - Preserves the number of digits (so leading zeros in the rotated string are
 * shown).
 * - Also prints a numeric interpretation (leading zeros dropped) and preserves
 * sign.
 *
 * Examples:
 * Input number: 12345, k=2 -> rotated: 45123 numeric: 45123
 * Input number: 10020, k=3 -> rotated: 02010 numeric: 2010
 * Input number: -1234, k=1 -> rotated: -4123 numeric: -4123
 */
public class rotation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter an integer (may be negative): ");
        String input = sc.next().trim();

        System.out.print("Enter rotation count k (positive => right rotation, negative => left): ");
        int k;
        try {
            k = Integer.parseInt(sc.next().trim());
        } catch (Exception e) {
            System.out.println("Invalid rotation count. Exiting.");
            sc.close();
            return;
        }

        if (input.length() == 0) {
            System.out.println("Empty input. Exiting.");
            sc.close();
            return;
        }

        boolean negative = false;
        String digits = input;
        if (digits.charAt(0) == '+' || digits.charAt(0) == '-') {
            if (digits.charAt(0) == '-')
                negative = true;
            digits = digits.substring(1);
        }

        if (digits.length() == 0) {
            System.out.println("No digits found. Exiting.");
            sc.close();
            return;
        }

        // validate digits
        if (!digits.matches("\\d+")) {
            System.out.println("Input contains non-digit characters. Exiting.");
            sc.close();
            return;
        }

        int n = digits.length();

        // normalize rotation to [0, n-1]
        int r = ((k % n) + n) % n; // r is effective right rotation

        String rotated;
        if (r == 0) {
            rotated = digits;
        } else {
            rotated = digits.substring(n - r) + digits.substring(0, n - r);
        }

        // numeric interpretation: strip leading zeros, but if all zeros -> "0"
        String numericStr = rotated.replaceFirst("^0+", "");
        if (numericStr.length() == 0)
            numericStr = "0";
        if (negative && !numericStr.equals("0"))
            numericStr = "-" + numericStr;

        // Print results
        System.out.println("Rotated (string, preserving digits): " + (negative ? "-" + rotated : rotated));
        System.out.println("Rotated (numeric interpretation): " + numericStr);

        sc.close();
    }
}
