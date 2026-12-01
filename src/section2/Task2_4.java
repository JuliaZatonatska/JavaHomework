package section2;

import java.util.Scanner;

public class Task2_4 {

    private static String toSevenBitString(int value) {
        String binary = Integer.toBinaryString(value & 0x7F);
        return String.format("%7s", binary).replace(' ', '0');
    }

    public static String toLittleEndian28Bit(int number) {
        int maxExclusive = (1 << 28) - 1;
        if (number <= 1 || number >= maxExclusive) {
            throw new IllegalArgumentException("Number must satisfy 1 < N < 2^28 - 1");
        }

        StringBuilder result = new StringBuilder(28);
        for (int i = 0; i < 4; i++) {
            int sevenBitByte = (number >>> (i * 7)) & 0x7F;
            result.append(toSevenBitString(sevenBitByte));
        }
        return result.toString();
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try {
            System.out.print("Введіть ціле число N (1 < N < 2^28 - 1): ");
            int number = Integer.parseInt(scanner.next().trim());

            String littleEndian = toLittleEndian28Bit(number);
            System.out.println("28-бітний little-endian: " + littleEndian);
        } catch (NumberFormatException e) {
            System.err.println("Помилка: введіть коректне ціле число.");
        } catch (IllegalArgumentException e) {
            System.err.println("Помилка: " + e.getMessage());
        }
    }
}
