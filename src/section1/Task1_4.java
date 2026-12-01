package section1;

public class Task1_4 {

    public static long calculateProduct(String[] args) {
        if (args == null || args.length == 0) {
            throw new IllegalArgumentException("Command-line arguments cannot be empty");
        }

        long product = 1;
        for (String arg : args) {
            int number = Integer.parseInt(arg);
            product *= number;
        }
        return product;
    }

    public static void main(String[] args) {
        try {
            long result = calculateProduct(args);
            System.out.println("Добуток чисел: " + result);
        } catch (NumberFormatException e) {
            System.err.println("Помилка: усі аргументи повинні бути цілими числами.");
        } catch (IllegalArgumentException e) {
            System.err.println("Помилка: " + e.getMessage());
        }
    }
}