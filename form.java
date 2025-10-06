import java.util.Scanner;

public class form {

    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);

        System.out.println("enter your name : ");
        String name=s.nextLine();
        System.out.println("enter your role number : ");
        int rolenum=s.nextInt();
        System.out.println("enter your age : ");
        int age=s.nextInt();
        System.out.println("enter your course : ");
        String course=s.nextLine();
        s.next();

        System.out.println("\n name:"+name+"\nrolenum:"+rolenum+"\nage:"+age+"\ncourse:\n"+course);
    }
    
}
