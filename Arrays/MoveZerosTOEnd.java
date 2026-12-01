public class MoveZerosTOEnd {
    public static void moveZeroes(int[] nums) {
        int k = 0;
        int j = 0;
        for(int num : nums){
            if(num != 0){
                nums[k++] = num;
                j++; 
            }
        }
        for(int i = j; i < nums.length; i++){
            nums[i] = 0;
        }
    }
    public static void main(String args[]){
        int arr[] = {0,1,4,0,1,3,0,7,0};
        moveZeroes(arr);
        for(int num : arr){
            System.out.print(num + " ");
        }
    }    
}
