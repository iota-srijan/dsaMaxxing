package in.iota.soCalledPatternsinDSA.SlidingWindow;

public class LCMinSizeSACum {
    public int minSubArrayLen(int target,int[] arr){
        int low = 0,high =0,sum =0;
        int res = Integer.MAX_VALUE;

        while(high<arr.length){
            sum = sum + arr[high];

            while(sum>=target){
                res = Math.min(res,high-low+1);
                sum = sum - arr[low];
                low++;
            }
            high++;

        }

        return res == Integer.MAX_VALUE?0:res;
    }
}
