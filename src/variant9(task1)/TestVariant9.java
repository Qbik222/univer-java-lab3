package variant9;

public class TestVariant9 {

    private static final double EPS = 1e-9;

    public static void main(String[] args) {
        testTask1();
        testTask2();
        testTask3();
        testTask4();
        testTask5();
        testTask6();
    }

    // ===== Test Task 1 =====
    private static void testTask1() {
        int[] input = {1, 5, 2, 9, 7};
        int expected = 7;

        int actual = Main.task1(input);

        if (actual == expected) {
            System.out.println("[TASK 1] Result: PASSED");
        } else {
            System.out.println("[TASK 1] Result: FAILED (Expected " + expected + ", but got " + actual + ")");
        }
    }

    // ===== Test Task 2 =====
    private static void testTask2() {
        int[] input = {2, 0, 1, 2, 1, 0, 1, 2, 0, 1, 0, 2, 1, 0, 2};
        int[] expected = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2};

        Main.task2(input);

        if (arraysEqual(input, expected)) {
            System.out.println("[TASK 2] Result: PASSED");
        } else {
            System.out.print("[TASK 2] Result: FAILED (Expected ");
            printIntArray(expected);
            System.out.print(" but got ");
            printIntArray(input);
            System.out.println(")");
        }
    }

    // ===== Test Task 3 =====
    private static void testTask3() {
        double[] input = {2.0, -1.0, 3.0, -5.0, 4.0, -2.0};

        // Expected values based on the problem statement
        double expectedMax = 4.0;
        double expectedSumBeforeLastPositive = -1.0; // 2 + (-1) + 3 + (-5)
        double[] expectedCompressed = {-1.0, -5.0, 4.0, -2.0, 0.0, 0.0}; // after removing in [1,3]

        // Call task3 to perform compression on the array
        Main.task3(input, 1.0, 3.0);

        // Independently compute max and sum-before-last-positive to verify logic
        double actualMax = computeMax(new double[]{2.0, -1.0, 3.0, -5.0, 4.0, -2.0});
        double actualSumBeforeLastPositive =
                computeSumBeforeLastPositive(new double[]{2.0, -1.0, 3.0, -5.0, 4.0, -2.0});

        boolean passed = true;

        if (!doubleEquals(actualMax, expectedMax)) {
            System.out.println("[TASK 3 - Max] Result: FAILED (Expected " + expectedMax + ", but got " + actualMax + ")");
            passed = false;
        }

        if (!doubleEquals(actualSumBeforeLastPositive, expectedSumBeforeLastPositive)) {
            System.out.println("[TASK 3 - Sum before last positive] Result: FAILED (Expected " +
                    expectedSumBeforeLastPositive + ", but got " + actualSumBeforeLastPositive + ")");
            passed = false;
        }

        if (!arraysEqual(input, expectedCompressed)) {
            System.out.print("[TASK 3 - Compression] Result: FAILED (Expected ");
            printDoubleArray(expectedCompressed);
            System.out.print(" but got ");
            printDoubleArray(input);
            System.out.println(")");
            passed = false;
        }

        if (passed) {
            System.out.println("[TASK 3] Result: PASSED");
        }
    }

    // ===== Test Task 4 =====
    private static void testTask4() {
        double[] input = {1.5, -2.0, 0.5, -3.0, 4.0};

        int expectedMinIndex = 3; // -3.0
        double expectedSumBetweenNegatives = 0.5; // between -2.0 and -3.0
        double[] expectedTransformed = {0.5, 1.5, -2.0, -3.0, 4.0}; // |x|<=1 moved to front, order preserved

        // Compute index of min and sum between negatives independently
        int actualMinIndex = computeMinIndex(input);
        double actualSumBetweenNegatives = computeSumBetweenFirstAndSecondNegative(input);

        // Call task4 to transform the array
        Main.task4(input);

        boolean passed = true;

        if (actualMinIndex != expectedMinIndex) {
            System.out.println("[TASK 4 - Min index] Result: FAILED (Expected " +
                    expectedMinIndex + ", but got " + actualMinIndex + ")");
            passed = false;
        }

        if (!doubleEquals(actualSumBetweenNegatives, expectedSumBetweenNegatives)) {
            System.out.println("[TASK 4 - Sum between negatives] Result: FAILED (Expected " +
                    expectedSumBetweenNegatives + ", but got " + actualSumBetweenNegatives + ")");
            passed = false;
        }

        if (!arraysEqual(input, expectedTransformed)) {
            System.out.print("[TASK 4 - Transformation] Result: FAILED (Expected ");
            printDoubleArray(expectedTransformed);
            System.out.print(" but got ");
            printDoubleArray(input);
            System.out.println(")");
            passed = false;
        }

        if (passed) {
            System.out.println("[TASK 4] Result: PASSED");
        }
    }

    // ===== Test Task 5 =====
    private static void testTask5() {
        double[] input = {-2.0, 5.0, -3.0, 10.0, 1.0};

        double expectedProductNegatives = 6.0; // (-2) * (-3)
        double expectedSumPosBeforeMax = 5.0;  // only 5.0 before 10.0
        double[] expectedReversed = {1.0, 10.0, -3.0, 5.0, -2.0};

        // Compute expected product and sum independently
        double actualProductNegatives = computeProductNegatives(input);
        double actualSumPosBeforeMax = computeSumPosBeforeMax(input);

        // Call task5 to reverse the array (and print info)
        Main.task5(input);

        boolean passed = true;

        if (!doubleEquals(actualProductNegatives, expectedProductNegatives)) {
            System.out.println("[TASK 5 - Product of negatives] Result: FAILED (Expected " +
                    expectedProductNegatives + ", but got " + actualProductNegatives + ")");
            passed = false;
        }

        if (!doubleEquals(actualSumPosBeforeMax, expectedSumPosBeforeMax)) {
            System.out.println("[TASK 5 - Sum of positives before max] Result: FAILED (Expected " +
                    expectedSumPosBeforeMax + ", but got " + actualSumPosBeforeMax + ")");
            passed = false;
        }

        if (!arraysEqual(input, expectedReversed)) {
            System.out.print("[TASK 5 - Reverse] Result: FAILED (Expected ");
            printDoubleArray(expectedReversed);
            System.out.print(" but got ");
            printDoubleArray(input);
            System.out.println(")");
            passed = false;
        }

        if (passed) {
            System.out.println("[TASK 5] Result: PASSED");
        }
    }

    // ===== Test Task 6 =====
    private static void testTask6() {
        int[] input = {1, 0, 5, -2, 0, 3, 4};

        int expectedPositiveCount = 4; // 1,5,3,4
        int expectedSumAfterLastZero = 7; // 3 + 4
        int[] expectedTransformed = {1, 0, -2, 0, 5, 3, 4}; // <=1 moved to front

        int actualPositiveCount = computePositiveCount(input);
        int actualSumAfterLastZero = computeSumAfterLastZero(input);

        Main.task6(input);

        boolean passed = true;

        if (actualPositiveCount != expectedPositiveCount) {
            System.out.println("[TASK 6 - Count positives] Result: FAILED (Expected " +
                    expectedPositiveCount + ", but got " + actualPositiveCount + ")");
            passed = false;
        }

        if (actualSumAfterLastZero != expectedSumAfterLastZero) {
            System.out.println("[TASK 6 - Sum after last zero] Result: FAILED (Expected " +
                    expectedSumAfterLastZero + ", but got " + actualSumAfterLastZero + ")");
            passed = false;
        }

        if (!arraysEqual(input, expectedTransformed)) {
            System.out.print("[TASK 6 - Transformation] Result: FAILED (Expected ");
            printIntArray(expectedTransformed);
            System.out.print(" but got ");
            printIntArray(input);
            System.out.println(")");
            passed = false;
        }

        if (passed) {
            System.out.println("[TASK 6] Result: PASSED");
        }
    }

    // ===== Helper methods for computations =====

    private static double computeMax(double[] arr) {
        double max = arr[0];
        for (double v : arr) {
            if (v > max) {
                max = v;
            }
        }
        return max;
    }

    private static double computeSumBeforeLastPositive(double[] arr) {
        int lastPositiveIndex = -1;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > 0) {
                lastPositiveIndex = i;
            }
        }
        double sum = 0.0;
        if (lastPositiveIndex > 0) {
            for (int i = 0; i < lastPositiveIndex; i++) {
                sum += arr[i];
            }
        }
        return sum;
    }

    private static int computeMinIndex(double[] arr) {
        int minIndex = 0;
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < arr[minIndex]) {
                minIndex = i;
            }
        }
        return minIndex;
    }

    private static double computeSumBetweenFirstAndSecondNegative(double[] arr) {
        int firstNeg = -1;
        int secondNeg = -1;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] < 0) {
                if (firstNeg == -1) {
                    firstNeg = i;
                } else {
                    secondNeg = i;
                    break;
                }
            }
        }
        double sum = 0.0;
        if (firstNeg != -1 && secondNeg != -1 && secondNeg - firstNeg > 1) {
            for (int i = firstNeg + 1; i < secondNeg; i++) {
                sum += arr[i];
            }
        }
        return sum;
    }

    private static double computeProductNegatives(double[] arr) {
        double product = 1.0;
        boolean hasNegative = false;
        for (double v : arr) {
            if (v < 0) {
                product *= v;
                hasNegative = true;
            }
        }
        return hasNegative ? product : 0.0;
    }

    private static double computeSumPosBeforeMax(double[] arr) {
        int maxIndex = 0;
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > arr[maxIndex]) {
                maxIndex = i;
            }
        }
        double sum = 0.0;
        for (int i = 0; i < maxIndex; i++) {
            if (arr[i] > 0) {
                sum += arr[i];
            }
        }
        return sum;
    }

    private static int computePositiveCount(int[] arr) {
        int count = 0;
        for (int v : arr) {
            if (v > 0) {
                count++;
            }
        }
        return count;
    }

    private static int computeSumAfterLastZero(int[] arr) {
        int lastZeroIndex = -1;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == 0) {
                lastZeroIndex = i;
            }
        }
        int sum = 0;
        if (lastZeroIndex != -1 && lastZeroIndex < arr.length - 1) {
            for (int i = lastZeroIndex + 1; i < arr.length; i++) {
                sum += arr[i];
            }
        }
        return sum;
    }

    // ===== Helper methods for comparisons =====

    private static boolean doubleEquals(double a, double b) {
        return Math.abs(a - b) <= EPS;
    }

    private static boolean arraysEqual(double[] a, double[] b) {
        if (a == null || b == null) {
            return a == b;
        }
        if (a.length != b.length) {
            return false;
        }
        for (int i = 0; i < a.length; i++) {
            if (!doubleEquals(a[i], b[i])) {
                return false;
            }
        }
        return true;
    }

    private static boolean arraysEqual(int[] a, int[] b) {
        if (a == null || b == null) {
            return a == b;
        }
        if (a.length != b.length) {
            return false;
        }
        for (int i = 0; i < a.length; i++) {
            if (a[i] != b[i]) {
                return false;
            }
        }
        return true;
    }

    // ===== Helper methods for printing arrays =====

    private static void printIntArray(int[] arr) {
        System.out.print("[");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]);
            if (i < arr.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.print("]");
    }

    private static void printDoubleArray(double[] arr) {
        System.out.print("[");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]);
            if (i < arr.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.print("]");
    }
}

