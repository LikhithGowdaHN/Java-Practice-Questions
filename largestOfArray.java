import java.util.Scanner;

public class largestOfArray {
    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        System.out.println("enter the size of the array :" );
        int n= s.nextInt();
        int [] a= new int[n];

        System.out.println("enter the elements of the array: ");
        for (int i=0;i<n;i++){
            System.out.println("element "+ (i +1) + " :");
            a[i]=s.nextInt();
        }

        int max=a[0];
        for(int j=0 ; j<a.length; j++){
            if(max<a[j]){
                max=a[j];
            }
        }
        System.out.println("largest element is: "+ max);
    }
    
}
