package section8;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.concurrent.ThreadLocalRandom;

public class Task8_3 {

    private static final long TIME_UNIT_MS = 100L;

    public static class ParkingLot {
        private final List<Integer> freeSpots;
        private final double ratePerUnitTime;
        private double totalRevenue;
        private int servedCars;
        private int rejectedCars;

        public ParkingLot(int capacity, double ratePerUnitTime) {
            if (capacity <= 0) {
                throw new IllegalArgumentException("Parking capacity N must be positive");
            }
            if (ratePerUnitTime <= 0) {
                throw new IllegalArgumentException("Rate m must be positive");
            }
            this.freeSpots = new ArrayList<>(capacity);
            for (int i = 1; i <= capacity; i++) {
                freeSpots.add(i);
            }
            this.ratePerUnitTime = ratePerUnitTime;
            this.totalRevenue = 0.0;
            this.servedCars = 0;
            this.rejectedCars = 0;
        }

        public synchronized Integer tryPark() {
            if (freeSpots.isEmpty()) {
                rejectedCars++;
                return null;
            }
            int randomIndex = ThreadLocalRandom.current().nextInt(freeSpots.size());
            return freeSpots.remove(randomIndex);
        }

        public synchronized double leaveParking(int spotNumber, long durationUnits) {
            if (spotNumber <= 0) {
                throw new IllegalArgumentException("Spot number must be positive");
            }
            if (durationUnits <= 0) {
                throw new IllegalArgumentException("Duration must be positive");
            }
            freeSpots.add(spotNumber);
            double payment = durationUnits * ratePerUnitTime;
            totalRevenue += payment;
            servedCars++;
            return payment;
        }

        public synchronized double getTotalRevenue() {
            return totalRevenue;
        }

        public synchronized int getServedCars() {
            return servedCars;
        }

        public synchronized int getRejectedCars() {
            return rejectedCars;
        }
    }

    public static class Car implements Runnable {
        private final String carName;
        private final ParkingLot parkingLot;
        private final long minStayUnits;
        private final long maxStayUnits;

        public Car(String carName, ParkingLot parkingLot, long minStayUnits, long maxStayUnits) {
            if (carName == null || carName.trim().isEmpty()) {
                throw new IllegalArgumentException("Car name cannot be null or empty");
            }
            if (parkingLot == null) {
                throw new IllegalArgumentException("Parking lot cannot be null");
            }
            if (minStayUnits <= 0 || maxStayUnits < minStayUnits) {
                throw new IllegalArgumentException("Invalid stay interval [t3, t4]");
            }
            this.carName = carName.trim();
            this.parkingLot = parkingLot;
            this.minStayUnits = minStayUnits;
            this.maxStayUnits = maxStayUnits;
        }

        @Override
        public void run() {
            Integer spot = parkingLot.tryPark();
            if (spot == null) {
                System.out.printf("%s приїхав, але всі місця зайняті — поїхав на іншу стоянку.%n", carName);
                return;
            }

            long stayUnits = ThreadLocalRandom.current().nextLong(minStayUnits, maxStayUnits + 1);
            System.out.printf("%s зайняв вільне місце №%d (час стоянки: %d од.).%n",
                    carName, spot, stayUnits);

            try {
                Thread.sleep(stayUnits * TIME_UNIT_MS);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.err.println("Потік для " + carName + " було перервано.");
            } finally {
                double payment = parkingLot.leaveParking(spot, stayUnits);
                System.out.printf("%s звільнив місце №%d та сплатив %.2f грн.%n",
                        carName, spot, payment);
            }
        }
    }

    public static void runSimulation(
            ParkingLot parkingLot,
            int totalCars,
            long minArrivalUnits,
            long maxArrivalUnits,
            long minStayUnits,
            long maxStayUnits
    ) throws InterruptedException {
        if (parkingLot == null) {
            throw new IllegalArgumentException("Parking lot cannot be null");
        }
        if (totalCars <= 0) {
            throw new IllegalArgumentException("Total number of cars must be positive");
        }
        if (minArrivalUnits < 0 || maxArrivalUnits < minArrivalUnits) {
            throw new IllegalArgumentException("Invalid arrival interval [t1, t2]");
        }
        if (minStayUnits <= 0 || maxStayUnits < minStayUnits) {
            throw new IllegalArgumentException("Invalid stay interval [t3, t4]");
        }

        List<Thread> carThreads = new ArrayList<>();

        for (int i = 1; i <= totalCars; i++) {
            if (i > 1) {
                long arrivalDelay = ThreadLocalRandom.current().nextLong(minArrivalUnits, maxArrivalUnits + 1);
                Thread.sleep(arrivalDelay * TIME_UNIT_MS);
            }
            Car car = new Car("Автомобіль №" + i, parkingLot, minStayUnits, maxStayUnits);
            Thread thread = new Thread(car);
            carThreads.add(thread);
            thread.start();
        }

        for (Thread thread : carThreads) {
            thread.join();
        }
    }

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Введіть кількість місць на стоянці (N): ");
            int capacity = Integer.parseInt(scanner.next().trim());

            System.out.print("Введіть мінімальний інтервал прибуття (t1): ");
            long t1 = Long.parseLong(scanner.next().trim());

            System.out.print("Введіть максимальний інтервал прибуття (t2): ");
            long t2 = Long.parseLong(scanner.next().trim());

            System.out.print("Введіть мінімальний час стоянки (t3): ");
            long t3 = Long.parseLong(scanner.next().trim());

            System.out.print("Введіть максимальний час стоянки (t4): ");
            long t4 = Long.parseLong(scanner.next().trim());

            System.out.print("Введіть оплату за одиницю часу (m): ");
            double rate = Double.parseDouble(scanner.next().trim().replace(',', '.'));

            System.out.print("Введіть загальну кількість автомобілів для моделювання: ");
            int totalCars = Integer.parseInt(scanner.next().trim());

            ParkingLot parkingLot = new ParkingLot(capacity, rate);
            System.out.println("\nПочаток моделювання роботи стоянки...");
            runSimulation(parkingLot, totalCars, t1, t2, t3, t4);

            System.out.println("\nПідсумки роботи стоянки:");
            System.out.println("  Обслуговано автомобілів: " + parkingLot.getServedCars());
            System.out.println("  Поїхало на іншу стоянку (немає місць): " + parkingLot.getRejectedCars());
            System.out.printf("  Загальна сума зароблених грошей: %.2f грн%n", parkingLot.getTotalRevenue());
        } catch (NumberFormatException e) {
            System.err.println("Помилка: введіть коректні числові значення.");
        } catch (IllegalArgumentException e) {
            System.err.println("Помилка: " + e.getMessage());
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.err.println("Моделювання перервано.");
        }
    }
}