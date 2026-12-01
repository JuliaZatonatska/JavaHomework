package section6;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class Task6_3 {

    private static void validateArray(double[] numbers) {
        if (numbers == null || numbers.length == 0) {
            throw new IllegalArgumentException("File does not contain any numbers");
        }
    }

    public static double[] readRealNumbers(String filePath) throws FileNotFoundException {
        if (filePath == null || filePath.trim().isEmpty()) {
            throw new IllegalArgumentException("File path cannot be null or empty");
        }

        File file = new File(filePath);
        List<Double> values = new ArrayList<>();

        try (Scanner scanner = new Scanner(file)) {
            while (scanner.hasNext()) {
                String token = scanner.next().replace(',', '.');
                values.add(Double.parseDouble(token));
            }
        }

        double[] result = new double[values.size()];
        for (int i = 0; i < values.size(); i++) {
            result[i] = values.get(i);
        }
        return result;
    }

    public static double calculateSum(double[] numbers) {
        validateArray(numbers);
        double sum = 0.0;
        for (double number : numbers) {
            sum += number;
        }
        return sum;
    }

    public static int countNegative(double[] numbers) {
        validateArray(numbers);
        int count = 0;
        for (double number : numbers) {
            if (number < 0) {
                count++;
            }
        }
        return count;
    }

    public static double getLastComponent(double[] numbers) {
        validateArray(numbers);
        return numbers[numbers.length - 1];
    }

    public static double findMax(double[] numbers) {
        validateArray(numbers);
        double max = numbers[0];
        for (int i = 1; i < numbers.length; i++) {
            if (numbers[i] > max) {
                max = numbers[i];
            }
        }
        return max;
    }

    public static double findMinAtEvenPositions(double[] numbers) {
        validateArray(numbers);
        if (numbers.length < 2) {
            throw new IllegalArgumentException("File must contain at least two components");
        }

        double min = numbers[1];
        for (int i = 3; i < numbers.length; i += 2) {
            if (numbers[i] < min) {
                min = numbers[i];
            }
        }
        return min;
    }

    public static void main(String[] args) {
        String filePath = "src/section6/input6_3.txt";

        try {
            double[] numbers = readRealNumbers(filePath);
            System.out.println("Компоненти файлу: " + Arrays.toString(numbers));
            System.out.println("1. Сума компонент файлу: " + calculateSum(numbers));
            System.out.println("2. Кількість від'ємних компонент: " + countNegative(numbers));
            System.out.println("3. Остання компонента файлу: " + getLastComponent(numbers));
            System.out.println("4. Найбільше значення: " + findMax(numbers));
            System.out.println("5. Найменше значення серед компонент з парними номерами: "
                    + findMinAtEvenPositions(numbers));
        } catch (FileNotFoundException e) {
            System.err.println("Помилка: файл '" + filePath + "' не знайдено.");
        } catch (NumberFormatException e) {
            System.err.println("Помилка: файл містить некоректні дані замість дійсних чисел.");
        } catch (IllegalArgumentException e) {
            System.err.println("Помилка: " + e.getMessage());
        }
    }
}