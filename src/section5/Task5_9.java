package section5;

import java.util.Scanner;

public class Task5_9 {

    public static String invertString(String text) {
        if (text == null) {
            throw new IllegalArgumentException("String cannot be null");
        }
        if (text.isEmpty()) {
            return "";
        }

        char[] chars = text.toCharArray();
        int left = 0;
        int right = chars.length - 1;

        while (left < right) {
            char temp = chars[left];
            chars[left] = chars[right];
            chars[right] = temp;
            left++;
            right--;
        }

        return new String(chars);
    }

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            String emptyTest = "";
            emptyTest = invertString(emptyTest);
            System.out.println("Інверсія порожнього рядка: \"" + emptyTest + "\" (довжина: " + emptyTest.length() + ")");

            System.out.print("Введіть рядок для інверсії: ");
            String text = scanner.nextLine();
            text = invertString(text);
            System.out.println("Результат у тій самій змінній рядка: \"" + text + "\"");
        } catch (IllegalArgumentException e) {
            System.err.println("Помилка: " + e.getMessage());
        }
    }
}
