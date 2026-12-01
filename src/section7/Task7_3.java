package section7;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Task7_3 {

    private static void validatePoemLines(List<String> lines) {
        if (lines == null || lines.isEmpty()) {
            throw new IllegalArgumentException("Poem lines list cannot be null or empty");
        }
        for (String line : lines) {
            if (line == null) {
                throw new IllegalArgumentException("Poem line cannot be null");
            }
        }
    }

    public static List<String> sortLinesByLength(List<String> lines) {
        validatePoemLines(lines);
        List<String> sortedLines = new ArrayList<>(lines);
        sortedLines.sort(Comparator.comparingInt(String::length));
        return sortedLines;
    }

    public static void printPoemLines(String header, List<String> lines) {
        validatePoemLines(lines);
        System.out.println(header);
        for (String line : lines) {
            System.out.printf("  [%2d] %s%n", line.length(), line);
        }
    }

    public static void main(String[] args) {
        List<String> poemLines = new ArrayList<>();
        poemLines.add("Як умру, то поховайте");
        poemLines.add("Мене на могилі");
        poemLines.add("Серед степу широкого");
        poemLines.add("На Вкраїні милій,");
        poemLines.add("Щоб лани широкополі,");
        poemLines.add("І Дніпро, і кручі");
        poemLines.add("Було видно, було чути,");
        poemLines.add("Як реве ревучий.");
        poemLines.add("Як понесе з України");
        poemLines.add("У синєє море");
        poemLines.add("Кров ворожу... отойді я");
        poemLines.add("І лани і гори —");
        poemLines.add("Все покину, і полину");
        poemLines.add("До самого Бога");
        poemLines.add("Молитися... а до того");
        poemLines.add("Я не знаю Бога.");
        poemLines.add("Поховайте та вставайте,");
        poemLines.add("Кайдани порвіте");
        poemLines.add("І вражою злою кров’ю");
        poemLines.add("Волю окропіте.");
        poemLines.add("І мене в сем’ї великій,");
        poemLines.add("В сем’ї вольній, новій,");
        poemLines.add("Не забудьте пом’янути");
        poemLines.add("Незлим тихим словом.");
        poemLines.add("кінець");
        poemLines.add("«Заповіт» Тараса Шевченка");

        try {
            printPoemLines("Початковий список рядків:", poemLines);
            System.out.println();

            List<String> sortedLines = sortLinesByLength(poemLines);
            printPoemLines("Рядки, відсортовані за зростанням довжини:", sortedLines);
        } catch (IllegalArgumentException e) {
            System.err.println("Помилка: " + e.getMessage());
        }
    }
}