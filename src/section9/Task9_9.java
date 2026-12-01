package section9;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Task9_9 {

    private static void validateText(String text) {
        if (text == null) {
            throw new IllegalArgumentException("Text cannot be null");
        }
    }

    public static String fetchPageHtml(String url) throws IOException, InterruptedException {
        if (url == null || url.trim().isEmpty()) {
            throw new IllegalArgumentException("URL cannot be null or empty");
        }

        URI uri = URI.create(url.trim());
        HttpClient client = HttpClient.newBuilder()
                .followRedirects(HttpClient.Redirect.NORMAL)
                .connectTimeout(Duration.ofSeconds(10))
                .build();

        HttpRequest request = HttpRequest.newBuilder()
                .uri(uri)
                .timeout(Duration.ofSeconds(15))
                .header("User-Agent", "Mozilla/5.0")
                .GET()
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
        if (response.statusCode() < 200 || response.statusCode() >= 300) {
            throw new IOException("HTTP error code: " + response.statusCode());
        }

        return response.body();
    }

    public static String extractPlainText(String html) {
        validateText(html);
        String cleaned = html
                .replaceAll("(?is)<script[^>]*>.*?</script>", " ")
                .replaceAll("(?is)<style[^>]*>.*?</style>", " ")
                .replaceAll("(?s)<!--.*?-->", " ")
                .replaceAll("<[^>]+>", " ")
                .replace("&nbsp;", " ")
                .replace("&amp;", "&")
                .replace("&quot;", "\"")
                .replace("&apos;", "'")
                .replace("&#39;", "'")
                .replace("&lt;", "<")
                .replace("&gt;", ">")
                .replace("&mdash;", "—")
                .replace("&ndash;", "–")
                .replace("&laquo;", "«")
                .replace("&raquo;", "»");

        return cleaned.replaceAll("\\s+", " ").trim();
    }

    public static int countCharacters(String text) {
        validateText(text);
        return text.length();
    }

    public static int countLettersAndDigits(String text) {
        validateText(text);
        int count = 0;
        for (int i = 0; i < text.length(); i++) {
            if (Character.isLetterOrDigit(text.charAt(i))) {
                count++;
            }
        }
        return count;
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

    public static void analyzeWebPage(String url, String html) {
        String plainText = extractPlainText(html);
        String preview = plainText.length() > 160 ? plainText.substring(0, 160) + "..." : plainText;

        System.out.println("\nРезультати текстового аналізу сторінки: " + url);
        System.out.println("Фрагмент тексту: \"" + preview + "\"");
        System.out.println("--------------------------------------------------");
        System.out.println("Загальна кількість символів: " + countCharacters(plainText));
        System.out.println("Кількість літер та цифр: " + countLettersAndDigits(plainText));
        System.out.println("Кількість слів: " + countWords(plainText));
        System.out.println("Кількість знаків пунктуації: " + countPunctuation(plainText));
        System.out.println("Кількість речень: " + countSentences(plainText));
    }

    public static void main(String[] args) {
        String defaultUrl = "https://uk.wikipedia.org/wiki/Java";

        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Введіть URL веб-сайту (або натисніть Enter для " + defaultUrl + "): ");
            String inputUrl = scanner.nextLine().trim();
            String targetUrl = inputUrl.isEmpty() ? defaultUrl : inputUrl;

            String html = fetchPageHtml(targetUrl);
            analyzeWebPage(targetUrl, html);
        } catch (IllegalArgumentException e) {
            System.err.println("Помилка вхідних даних: " + e.getMessage());
        } catch (IOException e) {
            System.err.println("Помилка під час завантаження сторінки: " + e.getMessage());
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.err.println("Запит до веб-сайту було перервано.");
        }
    }
}