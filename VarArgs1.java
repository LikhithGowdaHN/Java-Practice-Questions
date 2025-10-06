public class VarArgs1 {

    public static void  name(String... names){
        for(String n:names ){
            System.out.println(n);
        }
    }
    public static void main(String[] args) {
        name("likhith","naresh","naveen");
        
    }
    
}
