public class VectorExample {
    public static void main(String[] args) {
        List<String> vector = new Vector<>();

        vector.add("Apple");
        vector.add("Banana");
        vector.add("Cherry");

        System.out.println("Frist element : " + vector.get(0));

        System.out.println("vector element: ");
        for ( String fruit: vector) {
            System.out.println(fruit);
    }

    
    
}
