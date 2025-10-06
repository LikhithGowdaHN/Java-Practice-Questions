public class blocks {

    // Static block - executes once when the class is loaded
    static {
        System.out.println("Static block executed.");
    }

    // Instance block - executes each time an object of the class is created
    {
        System.out.println("Instance block executed.");
    }

    // Constructor
    public blocks() {
        System.out.println("Constructor executed.");
    }

    public static void main(String[] args) {
        System.out.println("Main method started.");

        // Creating the first instance of the class
        blocks obj1 = new blocks();

        // Creating the second instance of the class
        blocks obj2 = new blocks();

        System.out.println("Main method ended.");
    }
}