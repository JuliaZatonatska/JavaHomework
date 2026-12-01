package section7;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Task7_12 {

    public static class Node {
        int value;
        Node next;

        public Node(int value) {
            this.value = value;
            this.next = null;
        }
    }

    public static Node insertSorted(Node head, int value) {
        Node newNode = new Node(value);
        if (head == null || value <= head.value) {
            newNode.next = head;
            return newNode;
        }

        Node current = head;
        while (current.next != null && current.next.value < value) {
            current = current.next;
        }
        newNode.next = current.next;
        current.next = newNode;
        return head;
    }

    public static Node[] buildListsFromFile(String filePath) throws FileNotFoundException {
        if (filePath == null || filePath.trim().isEmpty()) {
            throw new IllegalArgumentException("File path cannot be null or empty");
        }

        File file = new File(filePath);
        Node firstList = null;
        Node secondList = null;
        boolean separatorFound = false;

        try (Scanner scanner = new Scanner(file)) {
            while (scanner.hasNext()) {
                int number = Integer.parseInt(scanner.next());
                if (!separatorFound) {
                    if (number < 0) {
                        separatorFound = true;
                    } else if (number > 0) {
                        firstList = insertSorted(firstList, number);
                    } else {
                        throw new IllegalArgumentException("Numbers in sets must be positive");
                    }
                } else {
                    if (number > 0) {
                        secondList = insertSorted(secondList, number);
                    } else {
                        throw new IllegalArgumentException("Second set must contain only positive numbers");
                    }
                }
            }
        }

        if (!separatorFound) {
            throw new IllegalArgumentException("Input file must contain a negative separator between sets");
        }

        return new Node[]{firstList, secondList};
    }

    public static Node mergeSortedLists(Node firstHead, Node secondHead) {
        if (firstHead == null) {
            return secondHead;
        }
        if (secondHead == null) {
            return firstHead;
        }

        Node mergedHead;
        Node firstCurrent = firstHead;
        Node secondCurrent = secondHead;

        if (firstCurrent.value <= secondCurrent.value) {
            mergedHead = firstCurrent;
            firstCurrent = firstCurrent.next;
        } else {
            mergedHead = secondCurrent;
            secondCurrent = secondCurrent.next;
        }

        Node tail = mergedHead;
        while (firstCurrent != null && secondCurrent != null) {
            if (firstCurrent.value <= secondCurrent.value) {
                tail.next = firstCurrent;
                firstCurrent = firstCurrent.next;
            } else {
                tail.next = secondCurrent;
                secondCurrent = secondCurrent.next;
            }
            tail = tail.next;
        }

        if (firstCurrent != null) {
            tail.next = firstCurrent;
        } else {
            tail.next = secondCurrent;
        }

        return mergedHead;
    }

    public static void printList(String label, Node head) {
        System.out.print(label + ": ");
        if (head == null) {
            System.out.println("порожній");
            return;
        }
        Node current = head;
        while (current != null) {
            System.out.print(current.value);
            if (current.next != null) {
                System.out.print(" -> ");
            }
            current = current.next;
        }
        System.out.println();
    }

    public static void main(String[] args) {
        String filePath = "src/section7/input7_12.txt";

        try {
            Node[] lists = buildListsFromFile(filePath);
            Node c1 = lists[0];
            Node c2 = lists[1];

            printList("Список C1", c1);
            printList("Список C2", c2);

            Node merged = mergeSortedLists(c1, c2);
            printList("Об'єднаний впорядкований список", merged);
        } catch (FileNotFoundException e) {
            System.err.println("Помилка: файл '" + filePath + "' не знайдено.");
        } catch (NumberFormatException e) {
            System.err.println("Помилка: файл містить некоректні дані замість цілих чисел.");
        } catch (IllegalArgumentException e) {
            System.err.println("Помилка: " + e.getMessage());
        }
    }
}