import java.util.InputMismatchException;
import java.util.LinkedList;
import java.util.Scanner;

public class MenuBasedLinkedList {
    public static void main(String[] args) {
        LinkedList<String> linkedList = new LinkedList<>();
        Scanner scanner = new Scanner(System.in);
        int choice=-1;

        do {
            System.out.println("\nMenu:");
            System.out.println("1. Add element");
            System.out.println("2. Delete element");
            System.out.println("3. Display elements");
            System.out.println("4. Check if list contains an element");
            System.out.println("5. Get element by index");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            try {
                choice = scanner.nextInt();
                scanner.nextLine(); // Consume newline
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter a number.");
                scanner.nextLine(); // Consume invalid input
                continue;
            }

            switch (choice) {
                case 1:
                    System.out.print("Enter element to add: ");
                    String elementToAdd = scanner.nextLine();
                    linkedList.add(elementToAdd);
                    System.out.println("Element added successfully");
                    break;

                case 2:
                    System.out.print("Enter element to remove: ");
                    String elementToRemove = scanner.nextLine();
                    if (linkedList.remove(elementToRemove)) {
                        System.out.println("Element removed successfully");
                    } else {
                        System.out.println("Element not found in the list");
                    }
                    break;

                case 3:
                    System.out.println("Elements in linked list:");
                    if (linkedList.isEmpty()) {
                        System.out.println("List is empty");
                    } else {
                        for (String element : linkedList) {
                            System.out.println(element);
                        }
                    }
                    break;

                case 4:
                    System.out.print("Enter element to check: ");
                    String elementToCheck = scanner.nextLine();
                    if (linkedList.contains(elementToCheck)) {
                        System.out.println("Element found in the list");
                    } else {
                        System.out.println("Element not found in the list");
                    }
                    break;

                case 5:
                    System.out.print("Enter index: ");
                    try {
                        int index = scanner.nextInt();
                        scanner.nextLine(); // Consume newline
                        if (index >= 0 && index < linkedList.size()) {
                            System.out.println("Element at index " + index + " is: " + linkedList.get(index));
                        } else {
                            System.out.println("Index out of range");
                        }
                    } catch (InputMismatchException e) {
                        System.out.println("Invalid input. Please enter a number.");
                        scanner.nextLine(); // Consume invalid input
                    }
                    break;

                case 6:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice. Please choose a valid option");
            }
        }while (choice != 6);
        scanner.close();
    }
}