public class arrindex {
    public static void main(String[] args) {
        int[] array = new int[5];
        try {
            array[0] = 20;r
            array[1] = 30;
            array[2] = 40;
            array[3] = 50;
            array[4] = 60; // corrected index
            array[5] = 70; // incorrect index
            for (int i = 0; i < array.length; i++) {
                System.out.println("Element at index " + i + " is " + array[i]);
            }
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Index is out of bounds: " + e.getMessage());
        }
    }
}
