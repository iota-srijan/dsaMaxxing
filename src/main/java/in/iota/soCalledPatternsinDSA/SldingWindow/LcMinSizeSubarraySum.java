package in.iota.soCalledPatternsinDSA.SldingWindow;

// LeetCode 209. Minimum Size Subarray Sum
// https://leetcode.com/problems/minimum-size-subarray-sum/
public class LcMinSizeSubarraySum {
    public int minSubArrayLen(int target, int[] nums) {
        int low = 0, high = 0, sum = 0;
        int res = Integer.MAX_VALUE;

        while (high < nums.length) {
            sum += nums[high];                      // grow the window

            while (sum >= target) {                 // shrink while it's still valid
                res = Math.min(res, high - low + 1);
                sum -= nums[low];
                low++;                              // only low moves here
            }

            high++;                                 // move high once per element
        }

        return res == Integer.MAX_VALUE ? 0 : res;  // 0 if no subarray found
    }
}
