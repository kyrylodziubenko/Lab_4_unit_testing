import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Main main = new Main();

        // КАЛЬКУЛЯТОР
        System.out.println("=== КАЛЬКУЛЯТОР ===");
        System.out.println("Input number a");
        int a = scanner.nextInt();

        System.out.println("Input number b");
        int b = scanner.nextInt();

        System.out.println("Chose operation +,-,/,*");
        String operation = scanner.next();

        switch (operation) {
            case "+":
                System.out.println("Result: " + main.sum(a, b));
                break;
            case "-":
                System.out.println("Result: " + main.sub(a, b));
                break;
            case "/":
                if (b != 0) {
                    System.out.println("Result: " + main.div(a, b));
                } else {
                    System.out.println("Error: Division by zero!");
                }
                break;
            case "*":
                System.out.println("Result: " + main.mul(a, b));
                break;
            default:
                System.out.println("Invalid operation!");
        }

        // МЕТОД 1: поиск максимального числа в массиве
        System.out.println("\n=== ПОИСК МАКСИМАЛЬНОГО ЧИСЛА ===");
        int[] numbers = {23, 45, 12, 67, 34, 89, 90};
        System.out.println("Массив чисел:");
        for (int num : numbers) {
            System.out.print(num + " ");
        }
        System.out.println("\nМаксимальное число: " + main.findMax(numbers));

        // МЕТОД 2: умножение матриц
        System.out.println("\n=== УМНОЖЕНИЕ МАТРИЦ ===");

        // Матрица 2х3
        int[][] matrix1 = {
                {1, 2, 3},
                {4, 5, 6}
        };

        // Матрица 3х2
        int[][] matrix2 = {
                {7, 8},
                {9, 10},
                {11, 12}
        };

        System.out.println("Первая матрица (2x3):");
        main.printMatrix(matrix1);
        System.out.println("Вторая матрица (3x2):");
        main.printMatrix(matrix2);

        int[][] result = main.multiplyMatrices(matrix1, matrix2);

        if (result != null) {
            System.out.println("Результат умножения (2x2):");
            main.printMatrix(result);
        }

        scanner.close();
    }

    // МЕТОДЫ КАЛЬКУЛЯТОРА
    public int sum(int a, int b) {
        return a + b;
    }

    public int div(int a, int b) {
        return a / b;
    }

    public int mul(int a, int b) {
        return a * b;
    }

    public int sub(int a, int b) {
        return a - b;
    }

    // МЕТОД 1 - пошук максимального числа в масиві
    public int findMax(int[] arr) {
        if (arr == null || arr.length == 0) {
            return 0;
        }
        int max = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
        }
        return max;
    }

    // множение матриць
    public int[][] multiplyMatrices(int[][] first, int[][] second) {
        // Проверка: можно ли умножать
        if (first[0].length != second.length) {
            System.out.println("Ошибка: Нельзя умножить матрицы!");
            return null;
        }

        int rows = first.length;      // результат
        int cols = second[0].length;  // столбці
        int common = first[0].length; // розмір в цілому

        int[][] result = new int[rows][cols];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                for (int k = 0; k < common; k++) {
                    result[i][j] += first[i][k] * second[k][j];
                }
            }
        }

        return result;
    }

    // метод для виведення матриці
    public void printMatrix(int[][] matrix) {
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                System.out.print(matrix[i][j] + "\t");
            }
            System.out.println();
        }
    }
}
