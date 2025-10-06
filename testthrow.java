public class testthrow {
    static void validate(int age){
        if(age<18){
            throw new ArithmeticException("not valid");
        }else{
            System.out.println("welecome to vote");
        }
    }
    public static void main(String[] args) {
        int age=17;

        try{
            validate(age);
        }catch(Exception e){
            System.out.println(e);
        }
        System.out.println("runnig");
    }
    
}
