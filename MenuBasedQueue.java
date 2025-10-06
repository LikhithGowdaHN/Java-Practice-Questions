import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class MenuBasedQueue {
    public static void main(String[] args) {
    Queue<Integer> queue= new LinkedList<>();
    Scanner scanner=new Scanner(System.in);
    int choice;
    int element;

    do{
        System.out.println("\nMenu");
        System.out.println("1. Add element to queue");
        System.out.println("2. Remove element from queue");
        System.out.println("3. Peek at front element");
        System.out.println("4. check if queue is empty");
        System.out.println("5. display element");
        System.out.println("6. exit");
        System.out.println("7. enter your choice: ");
        choice =scanner.nextInt();

        switch(choice){
            case 1:
            System.out.println("enter element to enqueue: ");
            element =scanner.nextInt();
            queue.offer(element);
            System.out.println("element enqueued.");
            break;

            case 2:
            Integer dequeuedInteger=queue.poll();
            if(dequeuedInteger!=null){
                System.out.println("dequeued element: "+dequeuedInteger);
            }else{
                System.out.println("queue is empty.connot dequeue element. ");
            }
            break;

            case 3:
            Integer frontElement = queue.peek();
            if(frontElement!=null){
                System.out.println("front element : "+frontElement);
            }else{
                System.out.println("queue is empty. no front element.");
            }
            break;

            case 4:
            if(queue.isEmpty()){
                System.out.println("queue is empty.");
            }else{
                System.out.println("queue is not empty.");
            }
            break;

            case 5:
            System.out.println("queue elements: "+queue);
            break;

            case 6:
            System.out.println("Exiting. " );
            break;

            default:
            System.out.println("invalid choice.");

        }

    }while(choice !=6);
    scanner.close();
    }
    
}
