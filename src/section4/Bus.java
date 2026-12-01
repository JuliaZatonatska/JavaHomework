package section4;

import java.time.Year;

public class Bus {
    private String driverName;
    private String busNumber;
    private int routeNumber;
    private String brand;
    private int startYear;
    private double mileage;

    public Bus() {
    }

    public Bus(String driverName, String busNumber, int routeNumber, String brand, int startYear, double mileage) {
        setDriverName(driverName);
        setBusNumber(busNumber);
        setRouteNumber(routeNumber);
        setBrand(brand);
        setStartYear(startYear);
        setMileage(mileage);
    }

    public String getDriverName() {
        return driverName;
    }

    public void setDriverName(String driverName) {
        if (driverName == null || driverName.trim().isEmpty()) {
            throw new IllegalArgumentException("Driver name cannot be null or empty");
        }
        this.driverName = driverName.trim();
    }

    public String getBusNumber() {
        return busNumber;
    }

    public void setBusNumber(String busNumber) {
        if (busNumber == null || busNumber.trim().isEmpty()) {
            throw new IllegalArgumentException("Bus number cannot be null or empty");
        }
        this.busNumber = busNumber.trim();
    }

    public int getRouteNumber() {
        return routeNumber;
    }

    public void setRouteNumber(int routeNumber) {
        if (routeNumber <= 0) {
            throw new IllegalArgumentException("Route number must be positive");
        }
        this.routeNumber = routeNumber;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        if (brand == null || brand.trim().isEmpty()) {
            throw new IllegalArgumentException("Brand cannot be null or empty");
        }
        this.brand = brand.trim();
    }

    public int getStartYear() {
        return startYear;
    }

    public void setStartYear(int startYear) {
        int currentYear = Year.now().getValue();
        if (startYear < 1950 || startYear > currentYear) {
            throw new IllegalArgumentException("Invalid start year: " + startYear);
        }
        this.startYear = startYear;
    }

    public double getMileage() {
        return mileage;
    }

    public void setMileage(double mileage) {
        if (mileage < 0) {
            throw new IllegalArgumentException("Mileage cannot be negative");
        }
        this.mileage = mileage;
    }

    @Override
    public String toString() {
        return String.format(
                "Автобус №%s | Маршрут: %d | Марка: %s | Водій: %s | Рік: %d | Пробіг: %.1f км",
                busNumber, routeNumber, brand, driverName, startYear, mileage
        );
    }
}