public class PivotElement {
    public static int pivotIndex(int[] nums) {
        int sum = 0;
        for(int num : nums){
            sum += num;
        }
        int csum = 0;
        for(int i = 0; i < nums.length; i++){
            int Rightsum = sum - csum - nums[i];
            if(csum == Rightsum){
                return i;
            }
            csum += nums[i];
        }
        return -1;
    }
    public static void main(String args[]){
        int nums[] = {1,7,3,6,5,6};
        System.out.println(pivotIndex(nums));
    }
}
