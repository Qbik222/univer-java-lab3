package variant9.task2;

import java.util.Random;
import java.util.Arrays;

public class MaxSumFinder {

    public static void main(String[] args) {
        int arraySize = 200;
        int windowSize = 10;

        int[] arr = generateRandomArray(arraySize, 0, 100);

        // Optionally print the full array
        System.out.println("Full array (size " + arraySize + "):");
        System.out.println(Arrays.toString(arr));
        System.out.println();

        Result result = findMaxSumWindow(arr, windowSize);

        System.out.println("Window size: " + windowSize);
        System.out.println("Maximum sum: " + result.maxSum);
        System.out.println("Starting index: " + result.startIndex);
        System.out.print("Sequence with maximum sum: ");
        System.out.println(Arrays.toString(result.windowElements));
    }

    private static int[] generateRandomArray(int size, int minInclusive, int maxInclusive) {
        Random random = new Random();
        int[] arr = new int[size];
        for (int i = 0; i < size; i++) {
            arr[i] = minInclusive + random.nextInt(maxInclusive - minInclusive + 1);
        }
        return arr;
    }

    private static Result findMaxSumWindow(int[] arr, int windowSize) {
        if (arr == null || arr.length < windowSize || windowSize <= 0) {
            throw new IllegalArgumentException("Array length must be >= window size and window size > 0.");
        }

        int currentSum = 0;
        for (int i = 0; i < windowSize; i++) {
            currentSum += arr[i];
        }

        int maxSum = currentSum;
        int maxStartIndex = 0;

        for (int start = 1; start <= arr.length - windowSize; start++) {
            currentSum = currentSum - arr[start - 1] + arr[start + windowSize - 1];
            if (currentSum > maxSum) {
                maxSum = currentSum;
                maxStartIndex = start;
            }
        }

        int[] windowElements = new int[windowSize];
        System.arraycopy(arr, maxStartIndex, windowElements, 0, windowSize);

        return new Result(maxSum, maxStartIndex, windowElements);
    }

    private static class Result {
        final int maxSum;
        final int startIndex;
        final int[] windowElements;

        Result(int maxSum, int startIndex, int[] windowElements) {
            this.maxSum = maxSum;
            this.startIndex = startIndex;
            this.windowElements = windowElements;
        }
    }
}

