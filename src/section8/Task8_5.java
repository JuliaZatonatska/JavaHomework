package section8;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;

public class Task8_5 {

    public enum RangeZone {
        SHORT_HAUL(1, "Ближня зона"),
        MEDIUM_HAUL(2, "Середня зона"),
        LONG_HAUL(3, "Дальня зона");

        private final int level;
        private final String description;

        RangeZone(int level, String description) {
            this.level = level;
            this.description = description;
        }

        public int getLevel() {
            return level;
        }

        public String getDescription() {
            return description;
        }
    }

    public static class Destination {
        private final String city;
        private final RangeZone requiredZone;

        public Destination(String city, RangeZone requiredZone) {
            if (city == null || city.trim().isEmpty()) {
                throw new IllegalArgumentException("Destination city cannot be null or empty");
            }
            if (requiredZone == null) {
                throw new IllegalArgumentException("Required range zone cannot be null");
            }
            this.city = city.trim();
            this.requiredZone = requiredZone;
        }

        public String getCity() {
            return city;
        }

        public RangeZone getRequiredZone() {
            return requiredZone;
        }

        @Override
        public String toString() {
            return city + " (" + requiredZone.getDescription() + ")";
        }
    }

    public static class Airport {
        private final BlockingQueue<String> terminals;
        private final BlockingQueue<String> gangways;

        public Airport(int terminalCount, int gangwayCount) {
            if (terminalCount <= 0 || gangwayCount <= 0) {
                throw new IllegalArgumentException("Terminal and gangway counts must be positive");
            }
            this.terminals = new ArrayBlockingQueue<>(terminalCount);
            for (int i = 1; i <= terminalCount; i++) {
                terminals.add("Термінал №" + i);
            }

            this.gangways = new ArrayBlockingQueue<>(gangwayCount);
            for (int i = 1; i <= gangwayCount; i++) {
                gangways.add("Трап №" + i);
            }
        }

        public String acquireBoardingPoint(Airplane airplane) throws InterruptedException {
            if (airplane == null) {
                throw new IllegalArgumentException("Airplane cannot be null");
            }
            if (airplane.getCapacity() > 180) {
                return terminals.take();
            }
            return gangways.take();
        }

        public void releaseBoardingPoint(Airplane airplane, String boardingPoint) {
            if (airplane == null || boardingPoint == null) {
                throw new IllegalArgumentException("Airplane and boarding point cannot be null");
            }
            if (airplane.getCapacity() > 180) {
                terminals.offer(boardingPoint);
            } else {
                gangways.offer(boardingPoint);
            }
        }
    }

    public static class Airplane implements Runnable {
        private final String flightCode;
        private final int capacity;
        private final RangeZone maxRange;
        private final Destination destination;
        private final Airport airport;

        public Airplane(String flightCode, int capacity, RangeZone maxRange, Destination destination, Airport airport) {
            if (flightCode == null || flightCode.trim().isEmpty()) {
                throw new IllegalArgumentException("Flight code cannot be null or empty");
            }
            if (capacity <= 0) {
                throw new IllegalArgumentException("Capacity must be positive");
            }
            if (maxRange == null || destination == null || airport == null) {
                throw new IllegalArgumentException("Range, destination, and airport cannot be null");
            }
            if (maxRange.getLevel() < destination.getRequiredZone().getLevel()) {
                throw new IllegalArgumentException(
                        "Airplane " + flightCode + " lacks flight range for destination " + destination.getCity()
                );
            }
            this.flightCode = flightCode.trim();
            this.capacity = capacity;
            this.maxRange = maxRange;
            this.destination = destination;
            this.airport = airport;
        }

        public int getCapacity() {
            return capacity;
        }

        @Override
        public void run() {
            String boardingPoint = null;
            try {
                System.out.printf("Рейс %s (місткість: %d, %s) прибув і очікує обслуговування.%n",
                        flightCode, capacity, maxRange.getDescription());

                boardingPoint = airport.acquireBoardingPoint(this);
                System.out.printf("Рейс %s зайняв [%s]. Почалась висадка пасажирів.%n",
                        flightCode, boardingPoint);

                Thread.sleep(400 + capacity * 2L);

                System.out.printf("Рейс %s [%s]: висадку завершено. Почалась посадка на напрямок %s.%n",
                        flightCode, boardingPoint, destination);

                Thread.sleep(400 + capacity * 2L);

                System.out.printf("Рейс %s звільнив [%s] та вилетів до м. %s.%n",
                        flightCode, boardingPoint, destination.getCity());
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.err.println("Обслуговування рейсу " + flightCode + " перервано.");
            } finally {
                if (boardingPoint != null) {
                    airport.releaseBoardingPoint(this, boardingPoint);
                }
            }
        }
    }

    public static void runSimulation(Airport airport, List<Airplane> airplanes) throws InterruptedException {
        if (airport == null || airplanes == null || airplanes.isEmpty()) {
            throw new IllegalArgumentException("Airport and airplane list cannot be null or empty");
        }

        List<Thread> threads = new ArrayList<>();
        for (Airplane airplane : airplanes) {
            Thread thread = new Thread(airplane);
            threads.add(thread);
            thread.start();
        }

        for (Thread thread : threads) {
            thread.join();
        }
    }

    public static void main(String[] args) {
        try {
            Airport airport = new Airport(2, 3);

            Destination warsaw = new Destination("Варшава", RangeZone.SHORT_HAUL);
            Destination berlin = new Destination("Берлін", RangeZone.SHORT_HAUL);
            Destination london = new Destination("Лондон", RangeZone.MEDIUM_HAUL);
            Destination rome = new Destination("Рим", RangeZone.MEDIUM_HAUL);
            Destination toronto = new Destination("Торонто", RangeZone.LONG_HAUL);

            List<Airplane> fleet = List.of(
                    new Airplane("PS-101", 260, RangeZone.LONG_HAUL, toronto, airport),
                    new Airplane("PS-204", 120, RangeZone.SHORT_HAUL, warsaw, airport),
                    new Airplane("PS-315", 210, RangeZone.MEDIUM_HAUL, london, airport),
                    new Airplane("PS-408", 95, RangeZone.SHORT_HAUL, berlin, airport),
                    new Airplane("PS-512", 240, RangeZone.LONG_HAUL, rome, airport),
                    new Airplane("PS-619", 150, RangeZone.MEDIUM_HAUL, london, airport)
            );

            runSimulation(airport, fleet);
            System.out.println("Усі рейси успішно обслуговано.");
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.err.println("Роботу аеропорту перервано.");
        } catch (IllegalArgumentException e) {
            System.err.println("Помилка: " + e.getMessage());
        }
    }
}