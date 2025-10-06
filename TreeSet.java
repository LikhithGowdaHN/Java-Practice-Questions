import java.util.SortedSet;

public class TreeSet {
    public static void main(String[] args) {
        TreeSet<String> treeSet= new TreeSet<>();

        treeSet.add("Banana");
        treeSet.add("Apple");
        treeSet.add("Cherry");
        treeSet.add("Papaya");
        treeSet.add("Akrut");
        treeSet.add("Avacado");
        treeSet.add("Strawberry");
        
        System.out.println("treeset: "+ treeSet);

        System.out.println("treeset contains 'apple' :"+treeSet.contains("Apple"));

        treeSet.remove("Banana");
        System.out.println("TreeSet after removing 'Banana':"+treeSet);

        System.out.println("Frist element : "+treeSet.first());
        System.out.println("Last element: "+treeSet.Last());

        SortedSet<String> headSet = treeSet.headSet("Cherry");
        System.out.println("HeadSet before 'Cherye':"+ headSet);

        SortedSet<String> subSet=treeSet.subSet("Apple","Cherry");
        System.out.println("subSet from 'Apple':"+subSet);
    }
    
}
