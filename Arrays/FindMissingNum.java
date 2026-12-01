public class FindMissingNum {
    public static int missingNumber(int[] nums) {
        int n = nums.length;
        int acsum = n * (n + 1) / 2;
        int arsum = 0;
        for(int num : nums){
            arsum += num;
        }
        return acsum - arsum;
    }
    public static void main(String args[]){
        int arr[] = {0,1,2,4,3};

        System.out.println(missingNumber(arr));
    }
}
