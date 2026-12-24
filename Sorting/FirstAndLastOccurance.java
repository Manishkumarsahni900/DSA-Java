package Sorting;
public class FirstAndLastOccurance {
    public static int[] searchRange(int[] nums, int target) {
        int ans[] = {-1,-1};
        if(nums.length == 0){
            return ans;
        }

        ans[0] = firstOccurence(nums,target);
        ans[1] = lastOccurence(nums,target);
        return ans;
    }
    public static int firstOccurence(int[] nums,int target){
        int st = 0;
        int end = nums.length-1;
        int ans = -1;
        while(st <= end){
            int mid = (st + end)/2;

            if(nums[mid] == target){
                ans = mid;
                end = mid - 1;
            }else if(target > nums[mid]){
                st = mid + 1;
            }else{
                end = mid-1;
            }
        }
        return ans;
    }
    public static int lastOccurence(int[] nums,int target){
        int st = 0;
        int end = nums.length-1;
        int ans = -1;
        while(st<=end){
            int mid = (st+end)/2;

            if(nums[mid]==target){
                ans = mid;
                st = mid+1;
            }else if(target>nums[mid]){
                st = mid+1;
            }else{
                end = mid-1;
            }
        }
        return ans;
    }
    public static void main(String[] args) {

    int nums[] = {5, 7, 7, 8, 8, 10};
    int target = 8;

    int result[] = searchRange(nums, target);

    System.out.println("First Occurrence: " + result[0]);
    System.out.println("Last Occurrence: " + result[1]);
}
}
