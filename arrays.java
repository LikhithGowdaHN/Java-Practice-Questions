public class Arrays {
    public static void main(String[] args) {
        int[] a;
        // System.out.println(a.length);
        System.out.println("1. int[] a; //Declared but not intitialized, no size defined");

        int [] b= new int[5];
        System.out.println("2. int[] b= new int[5];");
        System.out.println("Size of b: "+b.length);  //o/p size of b : 5

        int[] c =new int[0];
        System.out.println("3. int[] c = new int[0];");
        System.out.println("Size of c : " + c.length); //o/p size of c : 0

        try {
            int[] d = new int[-3];
        } catch (NegativeArraySizeException e) {
            System.out.println("4. int[] d = new int[-3];");
            System.out.println("Exception: Cannot create array with negative size - "+ e);
        }

        int [] e = new int['b']; //'b' has an ASCII value of 98
        System.out.println("5. int[] e = new int['b'];");
        System.out.println("Size of e (ASCII value of 'b'):"+ e.length);  //o/p size is 98

        // Displaying class names for eaach intitialized array
        System.out.println("Class names of inittialized arrays:");
        System.out.println("Class of b: " + b.getClass());
        System.out.println("Class of c: " + c.getClass());
        System.out.println("Class of e: " + e.getClass());
        System.out.println("Component type of b: " + b.getClass().getComponentType());
    }
}