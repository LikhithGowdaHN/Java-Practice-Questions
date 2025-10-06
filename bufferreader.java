import java.io.IOException;
import java.io.*;

public class bufferreader {
    

    public static void main(String[] args) {
        BufferedReader reader=new BufferedReader(new InputStreamReader(System.in));

        try{
            System.out.print("enter the name :");
            String input= reader.readLine();
            System.out.print("you entered: "+input);

        }catch(IOException e){
            System.out.println("an error occured while reading input. ");
        }
    }
    
}
