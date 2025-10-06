public class arraymanipulation {
    public static void main(String[] args) {

        int[] arr = {1, 2, 3, 4, 5};
//System.out.println("emnyter the array elements :");
        System.out.println("before");
        for (int i = 0; i < arr.length; i++) {
        System.out.print(arr[i] + " ");
        }

//System.out.println(arr.length);
        int start=0;
        int end=arr.length-1;
        while(start<=end){
            arr[start]=arr[end];
            start++;
            end--;   
        }
System.out.println(" \n after:");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }

    }
    
}
