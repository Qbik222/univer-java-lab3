package variant9;

public class Main {

    public static void main(String[] args) {
        // ===== Task 1 demo =====
        System.out.println("=== Task 1: Second largest element (unique numbers) ===");
        int[] task1Array = {5, 12, 3, 9, 20, 7};
        int secondMax = task1(task1Array);
        System.out.println("Second largest element: " + secondMax);
        System.out.println();

        // ===== Task 2 demo =====
        System.out.println("=== Task 2: Sort array of 0, 1, 2 ===");
        int[] task2Array = {2, 0, 1, 2, 1, 0, 1, 2, 0, 1, 0, 2, 1, 0, 2};
        task2(task2Array);
        System.out.print("Sorted array: ");
        printIntArray(task2Array);
        System.out.println();

        // ===== Task 3 demo =====
        System.out.println("=== Task 3: Real numbers (max, sum before last positive, remove in [a, b]) ===");
        double[] task3Array = {1.5, -2.0, 3.7, 0.0, 4.2, -1.3, 2.8};
        double a = 0.0;
        double b = 3.0;
        task3(task3Array, a, b);
        System.out.println();

        // ===== Task 4 demo =====
        System.out.println("=== Task 4: Real numbers (index of min, sum between 1st and 2nd negative, move |x|<=1 to front) ===");
        double[] task4Array = {1.0, -2.5, 0.5, 3.3, -1.2, 0.8, 2.0};
        task4(task4Array);
        System.out.println();

        // ===== Task 5 demo =====
        System.out.println("=== Task 5: Real numbers (product of negatives, sum of positives before max, reverse array) ===");
        double[] task5Array = {-2.0, 1.5, -1.0, 3.0, 0.5, -0.5};
        task5(task5Array);
        System.out.println();

        // ===== Task 6 demo =====
        System.out.println("=== Task 6: Integers (count positive, sum after last zero, move elements with integer part <=1 to front) ===");
        int[] task6Array = {2, 0, -3, 1, 4, 0, 1, -1, 5};
        task6(task6Array);
        System.out.println();
    }

    // ===== Task 1 =====
    // Find the second largest element in an array with unique numbers
    public static int task1(int[] arr) {
        // Check that array has enough elements
        if (arr == null || arr.length < 2) {
            throw new IllegalArgumentException("Масив повинен містити щонайменше 2 елементи.");
        }

        // Initialize largest and second largest elements
        int max = Integer.MIN_VALUE;
        int secondMax = Integer.MIN_VALUE;

        // Iterate through array to find largest and second largest
        for (int value : arr) {
            if (value > max) {
                // Update second largest and largest
                secondMax = max;
                max = value;
            } else if (value > secondMax) {
                // Update second largest if it is less than current value
                secondMax = value;
            }
        }

        return secondMax;
    }

    // ===== Task 2 =====
    // Sort an array of 0, 1, 2 in the order 0, 1, 2
    public static void task2(int[] arr) {
        // Counters for number of zeros, ones and twos
        int count0 = 0;
        int count1 = 0;
        int count2 = 0;

        // Count occurrences of each value
        for (int value : arr) {
            if (value == 0) {
                count0++;
            } else if (value == 1) {
                count1++;
            } else if (value == 2) {
                count2++;
            }
        }

        // Fill array in the order 0, then 1, then 2
        int index = 0;
        // Write zeros
        for (int i = 0; i < count0; i++) {
            arr[index++] = 0;
        }
        // Write ones
        for (int i = 0; i < count1; i++) {
            arr[index++] = 1;
        }
        // Write twos
        for (int i = 0; i < count2; i++) {
            arr[index++] = 2;
        }
    }

    // ===== Task 3 =====
    // For real numbers: find maximum; sum of elements before last positive; remove elements in range [a, b] (fill end with zeros)
    public static void task3(double[] arr, double a, double b) {
        if (arr == null || arr.length == 0) {
            System.out.println("Empty array.");
            return;
        }

        // Find maximum element
        double max = arr[0];
        for (double v : arr) {
            if (v > max) {
                max = v;
            }
        }
        System.out.println("Maximum element: " + max);

        // Find index of last positive element
        int lastPositiveIndex = -1;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > 0) {
                lastPositiveIndex = i;
            }
        }

        // Calculate sum of elements before last positive
        double sumBeforeLastPositive = 0.0;
        if (lastPositiveIndex > 0) {
            for (int i = 0; i < lastPositiveIndex; i++) {
                sumBeforeLastPositive += arr[i];
            }
        }
        System.out.println("Sum of elements before the last positive: " + sumBeforeLastPositive);

        // Remove elements in range [a, b] with left shift
        int writeIndex = 0;
        for (int i = 0; i < arr.length; i++) {
            // Copy only elements that are not in range [a, b]
            if (!(arr[i] >= a && arr[i] <= b)) {
                arr[writeIndex++] = arr[i];
            }
        }
        // Fill remaining positions with zeros
        while (writeIndex < arr.length) {
            arr[writeIndex++] = 0.0;
        }

        // Print modified array
        System.out.print("Array after removing elements in range [" + a + ", " + b + "]: ");
        printDoubleArray(arr);
    }

    // ===== Task 4 =====
    // For real numbers: find index of minimum; sum between first and second negative; move elements with |x|<=1 to the front
    public static void task4(double[] arr) {
        if (arr == null || arr.length == 0) {
            System.out.println("Empty array.");
            return;
        }

        // Find index of minimum element
        int minIndex = 0;
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < arr[minIndex]) {
                minIndex = i;
            }
        }
        System.out.println("Index of minimum element: " + minIndex);

        // Find indices of first and second negative elements
        int firstNegIndex = -1;
        int secondNegIndex = -1;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] < 0) {
                if (firstNegIndex == -1) {
                    firstNegIndex = i;
                } else {
                    secondNegIndex = i;
                    break;
                }
            }
        }

        // Calculate sum between first and second negative elements (excluding them)
        double sumBetweenNegatives = 0.0;
        if (firstNegIndex != -1 && secondNegIndex != -1 && secondNegIndex - firstNegIndex > 1) {
            for (int i = firstNegIndex + 1; i < secondNegIndex; i++) {
                sumBetweenNegatives += arr[i];
            }
        }
        System.out.println("Sum between first and second negative elements: " + sumBetweenNegatives);

        // Move elements with |x|<=1 to the front, preserving order
        double[] result = new double[arr.length];
        int index = 0;

        // First write elements with |x|<=1
        for (double v : arr) {
            if (Math.abs(v) <= 1.0) {
                result[index++] = v;
            }
        }
        // Then write remaining elements
        for (double v : arr) {
            if (Math.abs(v) > 1.0) {
                result[index++] = v;
            }
        }

        // Copy result back into input array
        System.arraycopy(result, 0, arr, 0, arr.length);

        // Print modified array
        System.out.print("Array after moving elements with |x|<=1 to the front: ");
        printDoubleArray(arr);
    }

    // ===== Task 5 =====
    // For real numbers: product of negatives; sum of positives before maximum; reverse array
    public static void task5(double[] arr) {
        if (arr == null || arr.length == 0) {
            System.out.println("Empty array.");
            return;
        }

        // Calculate product of negative elements
        double productNegatives = 1.0;
        boolean hasNegative = false;
        for (double v : arr) {
            if (v < 0) {
                productNegatives *= v;
                hasNegative = true;
            }
        }
        if (!hasNegative) {
            productNegatives = 0.0;
        }
        System.out.println("Product of negative elements: " + productNegatives);

        // Find index of maximum element
        int maxIndex = 0;
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > arr[maxIndex]) {
                maxIndex = i;
            }
        }

        // Calculate sum of positive elements before maximum
        double sumPositiveBeforeMax = 0.0;
        for (int i = 0; i < maxIndex; i++) {
            if (arr[i] > 0) {
                sumPositiveBeforeMax += arr[i];
            }
        }
        System.out.println("Sum of positive elements before maximum: " + sumPositiveBeforeMax);

        // Reverse array (swap elements from ends to center)
        int left = 0;
        int right = arr.length - 1;
        while (left < right) {
            double temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;
            left++;
            right--;
        }

        // Print array after reverse
        System.out.print("Array after reverse: ");
        printDoubleArray(arr);
    }

    // ===== Task 6 =====
    // For integers: count positives; sum after last zero; move elements with integer part <=1 to the front
    public static void task6(int[] arr) {
        if (arr == null || arr.length == 0) {
            System.out.println("Empty array.");
            return;
        }

        // Count number of positive elements
        int positiveCount = 0;
        for (int v : arr) {
            if (v > 0) {
                positiveCount++;
            }
        }
        System.out.println("Number of positive elements: " + positiveCount);

        // Find index of last zero element
        int lastZeroIndex = -1;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == 0) {
                lastZeroIndex = i;
            }
        }

        // Calculate sum of elements after last zero
        int sumAfterLastZero = 0;
        if (lastZeroIndex != -1 && lastZeroIndex < arr.length - 1) {
            for (int i = lastZeroIndex + 1; i < arr.length; i++) {
                sumAfterLastZero += arr[i];
            }
        }
        System.out.println("Sum of elements after the last zero: " + sumAfterLastZero);

        // Move elements with integer part <=1 (for ints: value <=1) to the front
        int[] result = new int[arr.length];
        int index = 0;

        // First write elements <=1
        for (int v : arr) {
            if (v <= 1) {
                result[index++] = v;
            }
        }
        // Then write remaining elements
        for (int v : arr) {
            if (v > 1) {
                result[index++] = v;
            }
        }
        System.arraycopy(result, 0, arr, 0, arr.length);

        System.out.print("Array after moving elements with integer part <=1 to the front: ");
        printIntArray(arr);
    }

    // ===== Helper methods for printing arrays =====

    // Print integer array
    private static void printIntArray(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]);
            if (i < arr.length - 1) {
                System.out.print(" ");
            }
        }
        System.out.println();
    }

    // Print double array
    private static void printDoubleArray(double[] arr) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]);
            if (i < arr.length - 1) {
                System.out.print(" ");
            }
        }
        System.out.println();
    }
}

