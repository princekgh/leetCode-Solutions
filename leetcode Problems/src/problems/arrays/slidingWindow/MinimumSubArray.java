package problems.arrays.slidingWindow;

public class MinimumSubArray {
    public int minSubArrayLen(int target, int[] nums) {
        int total_sum = 0,window_width = Integer.MAX_VALUE;
        int left = 0;
        for(int right = 0; right < nums.length; right++){
            total_sum += nums[right];
            while(total_sum >= target){
                window_width = Math.min(window_width, right - left + 1);
                total_sum -= nums[left];
                left++;
            }
        }
        return window_width == Integer.MAX_VALUE ? 0 : window_width;
    }
}
