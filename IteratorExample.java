import java.util.ArrayList;
import java.util.Iterator;

public class IteratorExample {
    public static void main(String[] args) {
        ArrayList<String> list = new ArrayList<>();
        list.add("Apple");
        list.add("Banana");
        list.add("Cherry");

        Iterator<String> iterator= list.iterator();

        System.out.println("iterating through the  ArrayList");
        while (iterator.hasNext()) 
        {
            String element = iterator.next();
            System.out.println(element);
            
        }

        iterator = list.iterator();
        while (iterator.hasNext()){
            String element = iterator.next();
            if(element.equals("Banana")){
                iterator.remove();
            }
        }
    }
    
}
