
import java.util.EmptyStackException;
import java.util.InputMismatchException;
import java.util.Stack;
import java.util.Scanner;

public class stack {
    public static void main(String[] args) {
        Stack<String> stack= new Stack<>();
        Scanner scanner = new Scanner(System.in);
        int choice;
        int element;

        do {
            System.out.println("\nMenu:");
            System.out.println("1. push element");
            System.out.println("2. pop element");
            System.out.println("3. peek at top elements");
            System.out.println("4. Check if stack contains an element");
            System.out.println("5. search fro an element");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            choice=scanner.nextInt();

           switch (choice) {
                case 1:
                    System.out.print("Enter element to push: ");
                    element = scanner.nextInt();
                    stack.push(element);
                    System.out.println("Element added successfully");
                    break;

                case 2:
                try{
                    System.out.println("popped element: "+element);
                }catch(EmptyStackException e){
                    System.out.println("Stack is empty.Cannot pop element");
                }
                
                    break;

                case 3:
                    try{
                        element=stack.peek();
                        System.out.println("Top element: "+element);
                    }catch (EmptyStackException e){
                        System.out.println("Stack is empty.cannot peek element");
                    }
                    break;

                case 4:
                    if (stack.empty()){
                        System.out.println("Stack is empty");
                    }else{
                        System.out.println("Stack is not empty");
                    }
                    break;

                case 5:
                    System.out.print("Enter element to search: ");
                    element = scanner.nextInt();
                    int position = stack.search(element);
                    if(position ==1){
                        System.out.println("Element not found in stack");
                    }else{
                        System.out.println("Element found at position: "+position);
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