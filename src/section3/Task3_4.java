package section3;

import java.util.Arrays;
import java.util.Scanner;

public class Task3_4 {

    private static int countDigits(int number) {
        long absValue = Math.abs((long) number);
        return String.valueOf(absValue).length();
    }

    public static int[] findMinDigitNumbers(int[] numbers) {
        if (numbers == null || numbers.length == 0) {
            throw new IllegalArgumentException("Array cannot be null or empty");
        }

        int minDigits = Integer.MAX_VALUE;
        for (int number : numbers) {
            int digits = countDigits(number);
            if (digits < minDigits) {
                minDigits = digits;
            }
        }

        int count = 0;
        for (int number : numbers) {
            if (countDigits(number) == minDigits) {
                count++;
            }
        }

        int[] result = new int[count];
        int index = 0;
        for (int number : numbers) {
            if (countDigits(number) == minDigits) {
                result[index++] = number;
            }
        }

        return result;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try {
            System.out.print("Введіть кількість елементів масиву: ");
            int n = Integer.parseInt(scanner.next().trim());
            if (n <= 0) {
                throw new IllegalArgumentException("Array size must be positive");
            }

            int[] numbers = new int[n];
            System.out.println("Введіть елементи масиву:");
            for (int i = 0; i < n; i++) {
                numbers[i] = Integer.parseInt(scanner.next().trim());
            }

            int[] minDigitNumbers = findMinDigitNumbers(numbers);
            System.out.println("Числа з мінімальною кількістю цифр: " + Arrays.toString(minDigitNumbers));
        } catch (NumberFormatException e) {
            System.err.println("Помилка: введіть коректні цілі числа.");
        } catch (IllegalArgumentException e) {
            System.err.println("Помилка: " + e.getMessage());
        }
    }
}