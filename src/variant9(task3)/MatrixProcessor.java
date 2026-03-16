package variant9.task3;

import java.util.Random;
import java.util.Arrays;

public class MatrixProcessor {

    public static void main(String[] args) {
        // Task 1 & Task 2 demonstration on a single matrix
        double[][] matrix = generateRandomSquareMatrix(4, -10.0, 10.0);

        System.out.println("=== Single matrix for Task 1 and Task 2 ===");
        printMatrix(matrix);

        System.out.println("\n--- Task 1: Count elements > Z for each column ---");
        double Z = 0.0;
        int[] counts = countGreaterThanZPerColumn(matrix, Z);
        System.out.println("Threshold Z = " + Z);
        System.out.println("Counts of elements > Z per column: " + Arrays.toString(counts));

        System.out.println("\n--- Task 2: Total sum of all negative elements ---");
        double totalNegativeSum = sumNegativeElements(matrix);
        System.out.println("Total sum of negative elements: " + totalNegativeSum);

        // Task 3 demonstration: functional part
        System.out.println("\n=== Task 3: Functional part (sumBelowDiagonal and random matrices) ===");

        int numberOfMatrices = 5;
        int matrixSize = 4;
        double minValue = -10.0;
        double maxValue = 10.0;

        double maxSumBelowDiagonal = Double.NEGATIVE_INFINITY;
        int maxIndex = -1;

        for (int i = 0; i < numberOfMatrices; i++) {
            double[][] m = generateRandomSquareMatrix(matrixSize, minValue, maxValue);
            double sumBelow = sumBelowDiagonal(m);

            System.out.println("\nMatrix #" + (i + 1) + ":");
            printMatrix(m);
            System.out.println("Sum of elements below main diagonal: " + sumBelow);

            if (sumBelow > maxSumBelowDiagonal) {
                maxSumBelowDiagonal = sumBelow;
                maxIndex = i;
            }
        }

        System.out.println("\nMaximum sum of elements below main diagonal among " + numberOfMatrices +
                " matrices: " + maxSumBelowDiagonal + " (Matrix #" + (maxIndex + 1) + ")");
    }

    // Task 1: Count elements > Z for each column
    public static int[] countGreaterThanZPerColumn(double[][] matrix, double Z) {
        if (matrix == null || matrix.length == 0 || matrix[0].length == 0) {
            return new int[0];
        }

        int rows = matrix.length;
        int cols = matrix[0].length;
        int[] counts = new int[cols];

        for (int col = 0; col < cols; col++) {
            int count = 0;
            for (int row = 0; row < rows; row++) {
                if (matrix[row][col] > Z) {
                    count++;
                }
            }
            counts[col] = count;
        }

        return counts;
    }

    // Task 2: Sum of all negative elements in the matrix
    public static double sumNegativeElements(double[][] matrix) {
        if (matrix == null || matrix.length == 0 || matrix[0].length == 0) {
            return 0.0;
        }

        double sum = 0.0;
        for (double[] row : matrix) {
            for (double value : row) {
                if (value < 0) {
                    sum += value;
                }
            }
        }
        return sum;
    }

    // Task 3: Functional method to sum elements below main diagonal
    public static double sumBelowDiagonal(double[][] matrix) {
        if (matrix == null || matrix.length == 0 || matrix[0].length == 0) {
            return 0.0;
        }

        int n = Math.min(matrix.length, matrix[0].length);
        double sum = 0.0;

        for (int i = 1; i < n; i++) {
            for (int j = 0; j < i; j++) {
                sum += matrix[i][j];
            }
        }
        return sum;
    }

    // Generate random square matrix of given size with values in [minValue, maxValue]
    public static double[][] generateRandomSquareMatrix(int size, double minValue, double maxValue) {
        if (size <= 0) {
            throw new IllegalArgumentException("Size must be positive.");
        }
        if (minValue > maxValue) {
            throw new IllegalArgumentException("minValue must be <= maxValue.");
        }

        Random random = new Random();
        double[][] matrix = new double[size][size];

        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                double value = minValue + (maxValue - minValue) * random.nextDouble();
                matrix[i][j] = value;
            }
        }
        return matrix;
    }

    // Helper method: print matrix nicely
    public static void printMatrix(double[][] matrix) {
        if (matrix == null) {
            System.out.println("null");
            return;
        }
        for (double[] row : matrix) {
            System.out.print("[");
            for (int j = 0; j < row.length; j++) {
                System.out.printf("%7.3f", row[j]);
                if (j < row.length - 1) {
                    System.out.print(" ");
                }
            }
            System.out.println(" ]");
        }
    }
}

