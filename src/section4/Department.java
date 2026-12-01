package section4;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Department {
    private String name;
    private final List<Position> positions;

    public class Position {
        private String title;
        private final List<String> employees;

        public Position(String title) {
            setTitle(title);
            this.employees = new ArrayList<>();
        }

        public String getTitle() {
            return title;
        }

        public void setTitle(String title) {
            if (title == null || title.trim().isEmpty()) {
                throw new IllegalArgumentException("Position title cannot be null or empty");
            }
            this.title = title.trim();
        }

        public void addEmployee(String employeeName) {
            if (employeeName == null || employeeName.trim().isEmpty()) {
                throw new IllegalArgumentException("Employee name cannot be null or empty");
            }
            String trimmedName = employeeName.trim();
            if (!employees.contains(trimmedName)) {
                employees.add(trimmedName);
            }
        }

        public List<String> getEmployees() {
            return Collections.unmodifiableList(employees);
        }

        @Override
        public String toString() {
            String staff = employees.isEmpty() ? "немає записів" : String.join(", ", employees);
            return String.format("Посада: %s (відділ «%s») | Співробітники: %s", title, Department.this.name, staff);
        }
    }

    public Department(String name) {
        setName(name);
        this.positions = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Department name cannot be null or empty");
        }
        this.name = name.trim();
    }

    public Position findPosition(String title) {
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Position title cannot be null or empty");
        }
        String trimmedTitle = title.trim();
        for (Position position : positions) {
            if (position.getTitle().equalsIgnoreCase(trimmedTitle)) {
                return position;
            }
        }
        return null;
    }

    public Position addPosition(String title) {
        if (findPosition(title) != null) {
            throw new IllegalArgumentException("Position already exists: " + title);
        }
        Position position = new Position(title);
        positions.add(position);
        return position;
    }

    public void recordEmployeeOnPosition(String positionTitle, String employeeName) {
        Position position = findPosition(positionTitle);
        if (position == null) {
            position = addPosition(positionTitle);
        }
        position.addEmployee(employeeName);
    }

    public List<Position> getPositions() {
        return Collections.unmodifiableList(positions);
    }
}