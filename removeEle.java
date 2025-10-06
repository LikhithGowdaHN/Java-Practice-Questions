public class removeEle {

    public static int [] removeElement(int[] nums, int val){
        int count = 0;
        for (int i=0;i<nums.length;i++){
            if(nums[i]!= val){
                count++;
            }
        }
        System.out.println(count);

        int[] newNums = new int[count];
        int newindex=0;
        for(int j=0;j<nums.length;j++){
            if(nums[j]!=val){
            newNums[newindex]=nums[j];
            newindex++;
            }
        }
        return newNums;
    }
    public static void main(String[] args) {
        int [] arr={10,20,10,40,50};
        int value=10;
        int[] result = removeElement(arr, value);

        for(int i=0;i<result.length;i++){
            System.out.println(result[i]);
        }
    }
    
}
