import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class testthrow1 {
    public static void main(String[] args) throws IOException, Exception{
        int i;
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        try {
            System.out.println("enter the number");
            i=Integer.parseInt(br.readLine());
            if (i<10)
            throw new ArithmeticException();
            else
            System.out.println(" i= "+i);
                
            

        }
        catch(IOException ex){
            System.out.println("some Input error");
        }
            catch(Exception ex) {
            System.out.println("some error");
            }
    }
    
}
