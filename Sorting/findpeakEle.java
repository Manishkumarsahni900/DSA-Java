package Sorting;
public class findpeakEle {
    public static int findPeakElement(int[] nums) {
        int n = nums.length;

        if(n == 1){
            return 0;
        }else if(nums[0] > nums[1]){
            return 0;
        }else if(nums[n-1] > nums[n-2]){
            return n-1;
        }else{
            int st = 1;
            int end = n-2;

            while(st <= end){
                int mid = (st + end) / 2;

                if(nums[mid] > nums[mid-1] && nums[mid] > nums[mid+1]){
                    return mid;
                }else if(nums[mid] < nums[mid+1]){
                    st = mid + 1;
                }else{
                    end = mid - 1;
                }
            }
        }
        return -1;
    }

    public static void main(String[] args) {

        int[] nums = {1, 2, 3, 1};

        int ans = findPeakElement(nums);

        System.out.println("Peak Element Index: " + ans);
        System.out.println("Peak Element: " + nums[ans]);
    }
}
