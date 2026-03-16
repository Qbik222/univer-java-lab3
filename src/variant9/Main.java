package variant9;

public class Main {

    public static void main(String[] args) {
        // ===== Завдання 1 =====
        System.out.println("=== Task 1: Second largest element (unique numbers) ===");
        int[] task1Array = {5, 12, 3, 9, 20, 7};
        int secondMax = task1(task1Array);
        System.out.println("Second largest element: " + secondMax);
        System.out.println();

        // ===== Завдання 2 =====
        System.out.println("=== Task 2: Sort array of 0, 1, 2 ===");
        int[] task2Array = {2, 0, 1, 2, 1, 0, 1, 2, 0, 1, 0, 2, 1, 0, 2};
        task2(task2Array);
        System.out.print("Sorted array: ");
        printIntArray(task2Array);
        System.out.println();

        // ===== Завдання 3 =====
        System.out.println("=== Task 3: Real numbers (max, sum before last positive, remove in [a, b]) ===");
        double[] task3Array = {1.5, -2.0, 3.7, 0.0, 4.2, -1.3, 2.8};
        double a = 0.0;
        double b = 3.0;
        task3(task3Array, a, b);
        System.out.println();

        // ===== Завдання 4 =====
        System.out.println("=== Task 4: Real numbers (index of min, sum between 1st and 2nd negative, move |x|<=1 to front) ===");
        double[] task4Array = {1.0, -2.5, 0.5, 3.3, -1.2, 0.8, 2.0};
        task4(task4Array);
        System.out.println();

        // ===== Завдання 5 =====
        System.out.println("=== Task 5: Real numbers (product of negatives, sum of positives before max, reverse array) ===");
        double[] task5Array = {-2.0, 1.5, -1.0, 3.0, 0.5, -0.5};
        task5(task5Array);
        System.out.println();

        // ===== Завдання 6 =====
        System.out.println("=== Task 6: Integers (count positive, sum after last zero, move elements with integer part <=1 to front) ===");
        int[] task6Array = {2, 0, -3, 1, 4, 0, 1, -1, 5};
        task6(task6Array);
        System.out.println();
    }

    // ===== Task 1 =====
    // Знайти другий за величиною елемент у масиві з унікальними числами
    public static int task1(int[] arr) {
        // Перевірка, що розмір масиву достатній
        if (arr == null || arr.length < 2) {
            throw new IllegalArgumentException("Масив повинен містити щонайменше 2 елементи.");
        }

        // Ініціалізація найбільшого та другого за величиною елементів
        int max = Integer.MIN_VALUE;
        int secondMax = Integer.MIN_VALUE;

        // Прохід масиву для пошуку максимального і другого за величиною
        for (int value : arr) {
            if (value > max) {
                // Оновлення другого за величиною та максимального
                secondMax = max;
                max = value;
            } else if (value > secondMax) {
                // Оновлення другого за величиною, якщо він менший за поточний елемент
                secondMax = value;
            }
        }

        return secondMax;
    }

    // ===== Task 2 =====
    // Відсортувати масив з елементами 0, 1, 2 у порядку 0, 1, 2
    public static void task2(int[] arr) {
        // Лічильники кількості нулів, одиниць та двійок
        int count0 = 0;
        int count1 = 0;
        int count2 = 0;

        // Підрахунок кількості кожного значення
        for (int value : arr) {
            if (value == 0) {
                count0++;
            } else if (value == 1) {
                count1++;
            } else if (value == 2) {
                count2++;
            }
        }

        // Заповнення масиву у порядку 0, потім 1, потім 2
        int index = 0;
        // Запис нулів
        for (int i = 0; i < count0; i++) {
            arr[index++] = 0;
        }
        // Запис одиниць
        for (int i = 0; i < count1; i++) {
            arr[index++] = 1;
        }
        // Запис двійок
        for (int i = 0; i < count2; i++) {
            arr[index++] = 2;
        }
    }

    // ===== Task 3 =====
    // Для дійсних чисел: знайти максимум; суму елементів перед останнім додатним; видалити елементи в діапазоні [a, b] (кінець заповнити нулями)
    public static void task3(double[] arr, double a, double b) {
        if (arr == null || arr.length == 0) {
            System.out.println("Empty array.");
            return;
        }

        // Пошук максимального елемента
        double max = arr[0];
        for (double v : arr) {
            if (v > max) {
                max = v;
            }
        }
        System.out.println("Maximum element: " + max);

        // Пошук індексу останнього додатного елемента
        int lastPositiveIndex = -1;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > 0) {
                lastPositiveIndex = i;
            }
        }

        // Обчислення суми елементів перед останнім додатним
        double sumBeforeLastPositive = 0.0;
        if (lastPositiveIndex > 0) {
            for (int i = 0; i < lastPositiveIndex; i++) {
                sumBeforeLastPositive += arr[i];
            }
        }
        System.out.println("Sum of elements before the last positive: " + sumBeforeLastPositive);

        // Видалення елементів у діапазоні [a, b] із зсувом вліво
        int writeIndex = 0;
        for (int i = 0; i < arr.length; i++) {
            // Копіюємо лише елементи, які не потрапляють у діапазон [a, b]
            if (!(arr[i] >= a && arr[i] <= b)) {
                arr[writeIndex++] = arr[i];
            }
        }
        // Заповнення решти масиву нулями
        while (writeIndex < arr.length) {
            arr[writeIndex++] = 0.0;
        }

        // Вивід зміненого масиву
        System.out.print("Array after removing elements in range [" + a + ", " + b + "]: ");
        printDoubleArray(arr);
    }

    // ===== Task 4 =====
    // Для дійсних чисел: знайти індекс мінімального елемента; суму між першим і другим від’ємним; перемістити елементи з |x|<=1 наперед
    public static void task4(double[] arr) {
        if (arr == null || arr.length == 0) {
            System.out.println("Empty array.");
            return;
        }

        // Пошук індексу мінімального елемента
        int minIndex = 0;
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < arr[minIndex]) {
                minIndex = i;
            }
        }
        System.out.println("Index of minimum element: " + minIndex);

        // Пошук індексів першого та другого від’ємних елементів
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

        // Обчислення суми між першим і другим від’ємними елементами (не включаючи їх)
        double sumBetweenNegatives = 0.0;
        if (firstNegIndex != -1 && secondNegIndex != -1 && secondNegIndex - firstNegIndex > 1) {
            for (int i = firstNegIndex + 1; i < secondNegIndex; i++) {
                sumBetweenNegatives += arr[i];
            }
        }
        System.out.println("Sum between first and second negative elements: " + sumBetweenNegatives);

        // Переміщення елементів з |x|<=1 наперед, зберігаючи порядок
        double[] result = new double[arr.length];
        int index = 0;

        // Спочатку записуємо елементи з |x|<=1
        for (double v : arr) {
            if (Math.abs(v) <= 1.0) {
                result[index++] = v;
            }
        }
        // Потім записуємо решту елементів
        for (double v : arr) {
            if (Math.abs(v) > 1.0) {
                result[index++] = v;
            }
        }

        // Копіювання результату назад у вхідний масив
        System.arraycopy(result, 0, arr, 0, arr.length);

        // Вивід зміненого масиву
        System.out.print("Array after moving elements with |x|<=1 to the front: ");
        printDoubleArray(arr);
    }

    // ===== Task 5 =====
    // Для дійсних чисел: добуток від’ємних; сума додатних перед максимальним; реверс масиву
    public static void task5(double[] arr) {
        if (arr == null || arr.length == 0) {
            System.out.println("Empty array.");
            return;
        }

        // Обчислення добутку від’ємних елементів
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

        // Пошук індексу максимального елемента
        int maxIndex = 0;
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > arr[maxIndex]) {
                maxIndex = i;
            }
        }

        // Обчислення суми додатних елементів перед максимальним
        double sumPositiveBeforeMax = 0.0;
        for (int i = 0; i < maxIndex; i++) {
            if (arr[i] > 0) {
                sumPositiveBeforeMax += arr[i];
            }
        }
        System.out.println("Sum of positive elements before maximum: " + sumPositiveBeforeMax);

        // Реверс масиву (обмін елементів місцями з країв до центру)
        int left = 0;
        int right = arr.length - 1;
        while (left < right) {
            double temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;
            left++;
            right--;
        }

        // Вивід масиву після реверсу
        System.out.print("Array after reverse: ");
        printDoubleArray(arr);
    }

    // ===== Task 6 =====
    // Для цілих чисел: кількість додатних; сума після останнього нуля; переміщення елементів з цілою частиною <=1 наперед
    public static void task6(int[] arr) {
        if (arr == null || arr.length == 0) {
            System.out.println("Empty array.");
            return;
        }

        // Підрахунок кількості додатних елементів
        int positiveCount = 0;
        for (int v : arr) {
            if (v > 0) {
                positiveCount++;
            }
        }
        System.out.println("Number of positive elements: " + positiveCount);

        // Пошук індексу останнього нульового елемента
        int lastZeroIndex = -1;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == 0) {
                lastZeroIndex = i;
            }
        }

        // Обчислення суми елементів після останнього нуля
        int sumAfterLastZero = 0;
        if (lastZeroIndex != -1 && lastZeroIndex < arr.length - 1) {
            for (int i = lastZeroIndex + 1; i < arr.length; i++) {
                sumAfterLastZero += arr[i];
            }
        }
        System.out.println("Sum of elements after the last zero: " + sumAfterLastZero);

        // Переміщення елементів з цілою частиною <=1 (для цілих це просто значення <=1) наперед
        int[] result = new int[arr.length];
        int index = 0;

        // Спочатку записуємо елементи <=1
        for (int v : arr) {
            if (v <= 1) {
                result[index++] = v;
            }
        }
        // Потім записуємо решту елементів
        for (int v : arr) {
            if (v > 1) {
                result[index++] = v;
            }
        }
        System.arraycopy(result, 0, arr, 0, arr.length);

        System.out.print("Array after moving elements with integer part <=1 to the front: ");
        printIntArray(arr);
    }

    // ===== Допоміжні методи для виводу масивів =====

    // Вивід цілочисельного масиву
    private static void printIntArray(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]);
            if (i < arr.length - 1) {
                System.out.print(" ");
            }
        }
        System.out.println();
    }

    // Вивід масиву дійсних чисел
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

