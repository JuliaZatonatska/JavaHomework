package section5;

import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Task5_3 {

    private static void validateText(String text) {
        if (text == null) {
            throw new IllegalArgumentException("Text cannot be null");
        }
    }

    public static int countCharacters(String text) {
        validateText(text);
        return text.length();
    }

    public static int countWords(String text) {
        validateText(text);
        Pattern wordPattern = Pattern.compile("[\\p{L}\\p{N}]+(?:['’\\-][\\p{L}\\p{N}]+)*");
        Matcher matcher = wordPattern.matcher(text);
        int count = 0;
        while (matcher.find()) {
            count++;
        }
        return count;
    }

    public static int countPunctuation(String text) {
        validateText(text);
        Pattern punctuationPattern = Pattern.compile("\\p{P}");
        Matcher matcher = punctuationPattern.matcher(text);
        int count = 0;
        while (matcher.find()) {
            count++;
        }
        return count;
    }

    public static int countSentences(String text) {
        validateText(text);
        String trimmed = text.trim();
        if (trimmed.isEmpty()) {
            return 0;
        }
        String[] parts = trimmed.split("[.!?…]+");
        int count = 0;
        for (String part : parts) {
            if (!part.trim().isEmpty()) {
                count++;
            }
        }
        return count;
    }

    public static void analyzeText(String label, String text) {
        validateText(text);
        System.out.println(label);
        System.out.println("Текст: \"" + text + "\"");
        System.out.println("Кількість символів: " + countCharacters(text));
        System.out.println("Кількість слів: " + countWords(text));
        System.out.println("Кількість знаків пунктуації: " + countPunctuation(text));
        System.out.println("Кількість речень: " + countSentences(text));
    }

    public static void main(String[] args) {
        String predefinedText = "Привіт, усім! Це тестовий рядок для дз з Java. Скільки тут речень? Для приготування класичного бісквіту виключно з трьох інгредієнтів візьміть 4 курячих яйця, 350 г цукру та 350 г пшеничного борошна. Спочатку увімкніть духовку розігріватися до 180°C і застеліть пергаментом лише дно форми діаметром 22–24 см, залишаючи боки сухими та незмащеними. У чисту й суху миску розбийте яйця (краще кімнатної температури), почніть збивати міксером, поступово всипаючи весь цукор, і продовжуйте збивати на максимальній швидкості 10–12 хвилин, доки маса не стане дуже густою, білою та не збільшиться в об'ємі в кілька разів (оскільки розпушувача немає, підйом залежить виключно від якості збивання яєць). Далі просійте борошно в яєчну масу в 3–4 підходи та дуже обережно втручайте його силіконовою лопаткою або ложкою рухами знизу вгору, щоб не посадити піну, але повністю розбити всі грудочки. Перекладіть густе тісто у форму, розрівняйте поверхню та випікайте на середньому рівні духовки близько 40–45 хвилин, категорично не відкриваючи дверцята перші 30 хвилин. Перевірте готовність дерев'яною шпажкою (вона має вийти сухою), після чого вимкніть духовку, прочиніть дверцята й дайте бісквіту постояти всередині 10 хвилин, а потім виріжте його ножем по краю форми та повністю остудіть на решітці.";

        try (Scanner scanner = new Scanner(System.in)) {
            analyzeText("Випадок 1 (текст визначено в програмі):", predefinedText);

            System.out.println();
            if (args != null && args.length > 0) {
                String commandLineText = String.join(" ", args);
                analyzeText("Випадок 2 (текст передано з командного рядка):", commandLineText);
            } else {
                System.out.print("Випадок 2 — введіть текст у консолі: ");
                String consoleText = scanner.nextLine();
                analyzeText("Результат для введеного тексту:", consoleText);
            }
        } catch (IllegalArgumentException e) {
            System.err.println("Помилка: " + e.getMessage());
        }
    }
}