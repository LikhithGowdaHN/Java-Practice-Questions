public class VarArgs {
    
    public static int sum(int... numbers){
        int total = 0;
        for(int num : numbers){
            total+=num;
        }
        return total; 
    }

    public static void main(String[] args) {
        System.out.println("sum of 1, 2: "+sum(1,2));
        System.out.println("the sum of 1,2,3,4,5: "+ sum(1,2,3,4,5));
    }
    
}
