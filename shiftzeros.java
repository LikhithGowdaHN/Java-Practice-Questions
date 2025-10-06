public class shiftzeros {
    public static void main(String[] args) {
        int [] arr={1,2,3,-1,0,5,0,6};
        int end=arr.length-1;
        int temp=0;
        int neg=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]==0){
                temp=arr[i];
                arr[end]=temp;
                end--;
            }
            if(arr[i]<0){
                neg =arr[i];
                arr[end]=neg;
            }
        }
        for(int j=0;j<arr.length;j++){
            System.out.println(arr[j]);
        }
    }
    
}
