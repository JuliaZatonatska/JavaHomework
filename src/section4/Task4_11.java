package section4;

import java.util.List;
import java.util.Scanner;

public class Task4_11 {

    public static void printAllPositions(Department department) {
        if (department == null) {
            throw new IllegalArgumentException("Department cannot be null");
        }

        System.out.println("Відділ: " + department.getName());
        List<Department.Position> positions = department.getPositions();
        if (positions.isEmpty()) {
            System.out.println("У відділі ще немає зареєстрованих посад.");
            return;
        }

        for (Department.Position position : positions) {
            System.out.println("  " + position);
        }
    }

    public static void printEmployeesByPosition(Department department, String positionTitle) {
        if (department == null) {
            throw new IllegalArgumentException("Department cannot be null");
        }
        if (positionTitle == null || positionTitle.trim().isEmpty()) {
            throw new IllegalArgumentException("Position title cannot be null or empty");
        }

        Department.Position position = department.findPosition(positionTitle);
        if (position == null) {
            System.out.println("Посаду «" + positionTitle.trim() + "» у відділі не знайдено.");
            return;
        }

        List<String> employees = position.getEmployees();
        System.out.println("Співробітники, які займали посаду «" + position.getTitle() + "»:");
        if (employees.isEmpty()) {
            System.out.println("  Записів про співробітників немає.");
        } else {
            for (String employee : employees) {
                System.out.println("  - " + employee);
            }
        }
    }

    public static void main(String[] args) {
        Department department = new Department("Відділ розробки програмного забезпечення");

        Department.Position leadDev = department.addPosition("Team Lead");
        leadDev.addEmployee("Коваленко О.П.");
        leadDev.addEmployee("Бондаренко М.С.");

        department.recordEmployeeOnPosition("Backend Developer", "Шевченко І.В.");
        department.recordEmployeeOnPosition("Backend Developer", "Ткаченко В.Ю.");
        department.recordEmployeeOnPosition("Backend Developer", "Мельник Т.Г.");

        department.recordEmployeeOnPosition("QA Engineer", "Савченко А.Д.");
        department.recordEmployeeOnPosition("QA Engineer", "Шевченко І.В.");

        printAllPositions(department);

        Scanner scanner = new Scanner(System.in);
        try {
            System.out.print("\nВведіть назву посади для пошуку співробітників: ");
            String queryPosition = scanner.nextLine();
            printEmployeesByPosition(department, queryPosition);
        } catch (IllegalArgumentException e) {
            System.err.println("Помилка: " + e.getMessage());
        }
    }
}