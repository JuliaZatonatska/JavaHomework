package section4;

import java.time.Year;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Task4_3 {

    private static void validateBusesArray(Bus[] buses) {
        if (buses == null || buses.length == 0) {
            throw new IllegalArgumentException("Bus array cannot be null or empty");
        }
        for (Bus bus : buses) {
            if (bus == null) {
                throw new IllegalArgumentException("Bus array cannot contain null elements");
            }
        }
    }

    public static Bus[] filterByRoute(Bus[] buses, int routeNumber) {
        validateBusesArray(buses);
        if (routeNumber <= 0) {
            throw new IllegalArgumentException("Route number must be positive");
        }

        List<Bus> result = new ArrayList<>();
        for (Bus bus : buses) {
            if (bus.getRouteNumber() == routeNumber) {
                result.add(bus);
            }
        }
        return result.toArray(new Bus[0]);
    }

    public static Bus[] filterByServiceYears(Bus[] buses, int minYears) {
        validateBusesArray(buses);
        if (minYears < 0) {
            throw new IllegalArgumentException("Service term cannot be negative");
        }

        int currentYear = Year.now().getValue();
        List<Bus> result = new ArrayList<>();
        for (Bus bus : buses) {
            if ((currentYear - bus.getStartYear()) > minYears) {
                result.add(bus);
            }
        }
        return result.toArray(new Bus[0]);
    }

    public static Bus[] filterByMileage(Bus[] buses, double minMileage) {
        validateBusesArray(buses);
        if (minMileage < 0) {
            throw new IllegalArgumentException("Mileage threshold cannot be negative");
        }

        List<Bus> result = new ArrayList<>();
        for (Bus bus : buses) {
            if (bus.getMileage() > minMileage) {
                result.add(bus);
            }
        }
        return result.toArray(new Bus[0]);
    }

    public static void printBuses(String header, Bus[] buses) {
        System.out.println("\n" + header);
        if (buses.length == 0) {
            System.out.println("Автобусів за заданим критерієм не знайдено.");
            return;
        }
        for (Bus bus : buses) {
            System.out.println("  " + bus);
        }
    }

    public static void main(String[] args) {
        Bus[] buses = {
                new Bus("Коваленко О.П.", "АА 1234 КА", 18, "Богдан А092", 2015, 320500.0),
                new Bus("Шевченко І.В.", "АА 5678 КВ", 24, "МАЗ 203", 2019, 185000.5),
                new Bus("Бондаренко М.С.", "АА 9012 КЕ", 18, "Електрон А185", 2021, 94200.0),
                new Bus("Мельник Т.Г.", "АА 3456 КІ", 114, "МАЗ 215", 2012, 490800.0),
                new Bus("Ткаченко В.Ю.", "АА 7890 КМ", 24, "Богдан А701", 2017, 260300.0)
        };

        Scanner scanner = new Scanner(System.in);

        try {
            System.out.print("Введіть номер маршруту: ");
            int targetRoute = Integer.parseInt(scanner.next().trim());

            System.out.print("Введіть мінімальний термін експлуатації (у роках): ");
            int minYears = Integer.parseInt(scanner.next().trim());

            System.out.print("Введіть мінімальний пробіг (у км): ");
            double minMileage = Double.parseDouble(scanner.next().trim().replace(',', '.'));

            printBuses("a) Автобуси на маршруті №" + targetRoute + ":", filterByRoute(buses, targetRoute));
            printBuses("b) Автобуси, що експлуатуються більше " + minYears + " років:", filterByServiceYears(buses, minYears));
            printBuses("c) Автобуси з пробігом більше " + minMileage + " км:", filterByMileage(buses, minMileage));
        } catch (NumberFormatException e) {
            System.err.println("Помилка: введіть коректні числові значення.");
        } catch (IllegalArgumentException e) {
            System.err.println("Помилка: " + e.getMessage());
        }
    }
}