package in.iota.soCalledPatternsinDSA.SlidingWindow;



public class GfgMaxSASizeK {
    public int maxSubarraySum(int[] arr, int k) {
        int n = arr.length;
        int low = 0, high = k-1;


        // sum of the first window: indexes low to high
        int sum = 0;

        int i = low;

        while(i<=high){
            sum = sum + arr[i];
            i++;
        }

        int maxSum = sum;


        while(high<n){
            maxSum = Math.max(maxSum,sum);

            low++;
            high++;
            sum= sum-arr[low-1];

            if(high == n)break;

            sum= sum + arr[high];
        }

        return maxSum;


    }
}

