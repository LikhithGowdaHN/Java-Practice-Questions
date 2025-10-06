import java.util.*;
public class scannerclass {
    public static void main(String[] args) {
        Scanner s1=new Scanner(System.in);
        int i=0;
        int size=4;
        for (i=0;i<size-1;i++){
            int number=s1.nextInt();
            System.out.println(number);


        }
        s1.close();
        
    }
    
}
