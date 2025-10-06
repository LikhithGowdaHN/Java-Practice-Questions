import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;

public class exphandling {
    public static void main(String[] args) {
        try{
            FileReader file = new FileReader("nonexitentfile.txt");

            BufferedReader fileinout=new BufferedReader(file);
        }
        catch(FileNotFoundException e){
            System.out.println("file not found");

        }
    }
    
}
