package section3;

public class Task3_15 {

    public static int calculateCheckDigit(long elevenDigitCode) {
        if (elevenDigitCode < 0 || elevenDigitCode > 99_999_999_999L) {
            throw new IllegalArgumentException("Code must be a valid 11-digit non-negative number");
        }

        long temp = elevenDigitCode;
        int sumEvenPositions = 0;
        int sumOddPositions = 0;

        for (int position = 2; position <= 12; position++) {
            int digit = (int) (temp % 10);
            if (position % 2 == 0) {
                sumEvenPositions += digit;
            } else {
                sumOddPositions += digit;
            }
            temp /= 10;
        }

        int total = sumOddPositions + 3 * sumEvenPositions;
        return (10 - (total % 10)) % 10;
    }

    public static String buildFullUpc(long elevenDigitCode) {
        int checkDigit = calculateCheckDigit(elevenDigitCode);
        return String.format("%011d%d", elevenDigitCode, checkDigit);
    }

    public static void main(String[] args) {
        try {
            if (args == null || args.length == 0) {
                throw new IllegalArgumentException("Command-line argument is missing");
            }
            if (!args[0].matches("\\d{11}")) {
                throw new IllegalArgumentException("Argument must consist of exactly 11 digits");
            }

            long elevenDigitCode = Long.parseLong(args[0]);
            int checkDigit = calculateCheckDigit(elevenDigitCode);
            String fullUpc = buildFullUpc(elevenDigitCode);

            System.out.println("Контрольна цифра: " + checkDigit);
            System.out.println("Повний код UPC: " + fullUpc);
        } catch (IllegalArgumentException e) {
            System.err.println("Помилка: " + e.getMessage());
        }
    }
}