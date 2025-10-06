public class fina {
    public static void main(String[] args) {
        try{
            int data=50/0;
        }catch (Exception e){
            System.out.println("Exception caught:"+e);
        }
        finally{
            System.out.println("This is finally block");
        }
    }
    
}
