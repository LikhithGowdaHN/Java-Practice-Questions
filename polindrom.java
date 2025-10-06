public class polindrom{
    public static boolean isPloindrome(int x){
        String temp=toString(x);
        int start=0;
        int end=temp.length();
        while(start>end){
           if(temp[start]==temp[end]){
            start++;
            end--;
            return true;
           }else{
            return false;
           }
        }
    }

    public static void main(String[] args) {
        int num=010;
        System.out.println(isPloindrome(num));
    }
}