package block2.ex2;

import java.util.Arrays;

/**
 * Bug Hunt Exercise (Block 2 — L02 Control Structures & Arrays).
 * <p>
 * Every method below compiles cleanly, but contains realistic bugs.
 * Run Main.java to see all 5 failing tests. Fix ONLY this file until
 * every test prints [PASS], and be ready to explain WHY each bug occurred.
 */
public class BuggyPayrollProcessor {

    /**
     * Expected tax rate by tier:
     * "LOW"    -> 10
     * "MEDIUM" -> 20
     * "HIGH"   -> 30
     * anything else (including null) -> -1
     */
    public static int taxPercentForTier(String tier) {
        int rate =
                switch (tier) {
                    case null -> -1;
                    case "LOW" -> 10;
                    case "MEDIUM" -> 20;
                    case "HIGH" -> 30;
                    default -> -1;
                };
        return rate;
    }

    /**
     * Returns true if iban is non-null and starts with "DE", false otherwise.
     */
    public static boolean isGermanIban(String iban) {
        return iban != null && iban.startsWith("DE");
    }

    /**
     * Rules:
     * balance <= 0                -> "INSUFFICIENT_FUNDS"
     * balance > 0 && !verified    -> "PENDING_VERIFICATION"
     * balance > 0 && verified     -> "APPROVED"
     */
    public static String transferStatus(int balance, boolean verified) {
        if (balance <= 0) {
            return  "INSUFFICIENT_FUNDS";
        } else if (balance > 0) {
            if (verified) {
                return "APPROVED";
            } else {
                return "PENDING_VERIFICATION";
            }
        }
        return "";
    }

    /**
     * Adds bonus to every element of salaries in place.
     * Does nothing safely if salaries is null.
     */
    public static void applyFlatRaise(int[] salaries, int bonus) {
        if (salaries != null) {
            for (int i = 0; i < salaries.length; i++) {
                salaries[i] = salaries[i] + bonus;
            }
        }
    }

    /**
     * Returns a NEW array containing the elements of salaries sorted ascending
     * using Insertion Sort, without modifying the caller's original array.
     * Returns null if salaries is null.
     */
    public static int[] sortedCopyAscending(int[] salaries) {
        if (salaries == null) {
            return null;
        }
        int[] copy = Arrays.copyOf(salaries, salaries.length);
        for (int i = 1; i < copy.length; i++) {
            int key = copy[i];
            int j = i - 1;
            while (j >= 0 && copy[j] > key) {
                copy[j + 1] = copy[j];
                j--;
            }
            copy[j + 1] = key;
        }
        return copy;
    }
}
