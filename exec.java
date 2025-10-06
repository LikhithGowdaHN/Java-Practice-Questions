package part2;

public class exec {
    public static void main(String[] args) {
        int [] number= {4,8,16,32,63,128};
        int [] demon={2,0,4,4,0,8};

        try{
        for(int i=0;i<number.length;i++) 
        try{
            System.out.println(number[i]/demon[i]+"="+number[i]/demon[i]);
        }
        catch(ArithmeticException e){
            System.out.println("Error"+ e);

        }
    }
        catch(ArrayIndexOutOfBoundsException e1){
            System.out.println("Error"+ e1);
        }
        System.out.println("running....");
    }
}
