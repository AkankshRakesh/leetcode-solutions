class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long[] suffix = new long[n];

        for(int i = n - 2; i >= 0; i--){
            long next = i + 2 < n ? suffix[i + 2] : 0;
            suffix[i] = suffix[i + 1] + nums[i + 1];
            // System.out.println(suffix[i] + " " + i + " " + (n - i - 1));
        }

        long currSum = 0;
        long minAvg = Long.MAX_VALUE;
        int ans = 0;
        for(int i = 0; i < n; i++){
            currSum += nums[i];
            long left = currSum / (i + 1);
            long right = i == n - 1 ? 0 : suffix[i] / (n - i - 1);

            // System.out.println((int)Math.abs(left - right) + " " + left + " " + right);

            long diff = (long)Math.abs(left - right);

            if(diff < minAvg){
                minAvg = diff;
                ans = i;
            }
        }

        return ans;
    }
}