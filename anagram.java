import java.util.Arrays;
import java.util.Scanner;

public class anagram {

    public static boolean checkIf(String str,String str1){
        if(str.length()!=str1.length()){
            return false;
        }
        char [] charArray1=str.toCharArray();
        char [] charArray2=str1.toCharArray();

        Arrays.sort(charArray1);
        Arrays.sort(charArray2);
        return Arrays.equals(charArray1,charArray2);
    }
    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        System.out.println("enter the first strring; ");
        String str1=s.nextLine();
        System.out.println("enter the second string: ");
        String str2=s.nextLine();

        boolean answer=checkIf(str1, str2);

        if(answer==true){
            System.out.println("equal");
        }else{
            System.out.println("not equal");
        }
    }
}
