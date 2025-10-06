import java.util.Scanner;

public class addnum {
    
    public static void main(String[] args) {
        Scanner s1= new Scanner(System.in);

        System.out.println("enter the first number: ");
        int num1=s1.nextInt();

        System.out.println("enter the second number:");
        int num2=s1.nextInt();

        System.out.println("addition of 2 num is :" +  (num1+num2));
        System.out.println("multiplication of two num: " + (num1*num2));
        System.out.println("substraction of two num: " + (num1-num2));
        System.out.println("divison of two num: " + (num1/num2));


        //difference between the println and print

        System.out.print("i am likhith");

        System.out.print("gowda");


    }
}
