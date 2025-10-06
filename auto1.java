public class auto1 {
    public static void main(String[] args) {
        int num=10;
        Integer wrappedNum=num;
        System.out.println("autoboxed Integer : "+wrappedNum);

        Integer boxedNum= Integer.valueOf(20);
        int unboxedNum=boxedNum;
        System.out.println("unboxed int: "+unboxedNum);

        java.util.ArrayList<Integer> number=new java.util.ArrayList<>();


        number.add(20);
        number.add(30);

        System.out.println("arraylist elements: "+number);
        System.out.println("single elemensts : "+number.get(0));

    
    }
    
}
