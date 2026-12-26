package block2.ex2;

import java.util.Arrays;

/**
 * Test harness for the Block 2 Bug Hunt.
 * Do NOT modify these assertions — fix BuggyPayrollProcessor.java instead.
 */
public class Main {
    public static void main(String[] args) {
        runTest("Test 1 - taxPercentForTier", Main::test1TaxTiers);
        runTest("Test 2 - isGermanIban", Main::test2GermanIban);
        runTest("Test 3 - transferStatus", Main::test3TransferStatus);
        runTest("Test 4 - applyFlatRaise", Main::test4FlatRaise);
        runTest("Test 5 - sortedCopyAscending", Main::test5SortedCopy);
    }

    private static void test1TaxTiers() {
        int low = BuggyPayrollProcessor.taxPercentForTier("LOW");
        int med = BuggyPayrollProcessor.taxPercentForTier("MEDIUM");
        int high = BuggyPayrollProcessor.taxPercentForTier("HIGH");
        int missing = BuggyPayrollProcessor.taxPercentForTier(null);
        int unknown = BuggyPayrollProcessor.taxPercentForTier("OTHER");

        assertTrue(low == 10, "LOW expected 10, got " + low);
        assertTrue(med == 20, "MEDIUM expected 20, got " + med);
        assertTrue(high == 30, "HIGH expected 30, got " + high);
        assertTrue(missing == -1, "null expected -1, got " + missing);
        assertTrue(unknown == -1, "OTHER expected -1, got " + unknown);
    }

    private static void test2GermanIban() {
        assertTrue(BuggyPayrollProcessor.isGermanIban("DE8937040044"), "DE8937040044 should be true");
        assertTrue(!BuggyPayrollProcessor.isGermanIban("FR1420041010"), "FR1420041010 should be false");
        assertTrue(!BuggyPayrollProcessor.isGermanIban(null), "null should return false");
    }

    private static void test3TransferStatus() {
        String s1 = BuggyPayrollProcessor.transferStatus(500, true);
        String s2 = BuggyPayrollProcessor.transferStatus(500, false);
        String s3 = BuggyPayrollProcessor.transferStatus(0, true);
        String s4 = BuggyPayrollProcessor.transferStatus(0, false);

        assertTrue("APPROVED".equals(s1), "(500, true) expected APPROVED, got " + s1);
        assertTrue("PENDING_VERIFICATION".equals(s2), "(500, false) expected PENDING_VERIFICATION, got " + s2);
        assertTrue("INSUFFICIENT_FUNDS".equals(s3), "(0, true) expected INSUFFICIENT_FUNDS, got " + s3);
        assertTrue("INSUFFICIENT_FUNDS".equals(s4), "(0, false) expected INSUFFICIENT_FUNDS, got " + s4);
    }

    private static void test4FlatRaise() {
        int[] s = {3000, 4000, 5000};
        BuggyPayrollProcessor.applyFlatRaise(s, 500);
        assertTrue(Arrays.equals(s, new int[]{3500, 4500, 5500}),
                "expected [3500, 4500, 5500], got " + Arrays.toString(s));
        BuggyPayrollProcessor.applyFlatRaise(null, 500);
    }

    private static void test5SortedCopy() {
        int[] orig = {5000, 2000, 4000, 1000};
        int[] sorted = BuggyPayrollProcessor.sortedCopyAscending(orig);
        assertTrue(Arrays.equals(sorted, new int[]{1000, 2000, 4000, 5000}),
                "sorted expected [1000, 2000, 4000, 5000], got " + Arrays.toString(sorted));
        assertTrue(Arrays.equals(orig, new int[]{5000, 2000, 4000, 1000}),
                "original array was mutated! Got " + Arrays.toString(orig));
        assertTrue(BuggyPayrollProcessor.sortedCopyAscending(null) == null,
                "null input should return null");
    }

    private static void runTest(String name, Runnable test) {
        try {
            test.run();
            System.out.println("[PASS] " + name);
        } catch (AssertionError | Exception e) {
            System.out.println("[FAIL] " + name + " -> " + e.getClass().getSimpleName() + ": " + e.getMessage());
        }
    }

    private static void assertTrue(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }
}
