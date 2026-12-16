class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;
        if(n < 3) return n;

        int[] left = new int[n];
        int[] right = new int[n];
        Arrays.fill(left, 1);
        Arrays.fill(right, 1);

        for(int i = n - 2; i >= 0; i--){
            if(nums[i + 1] >= nums[i]) right[i] = right[i + 1] + 1;
        }

        for(int i = 1; i < n; i++){
            if(nums[i - 1] <= nums[i]) left[i] = left[i - 1] + 1;
        }

        int ans = 1;
        for(int i = 1; i < n - 1; i++){
            if(nums[i - 1] <= nums[i + 1]){
                ans = Math.max(ans, left[i - 1] + right[i + 1] + 1); 
            }
            ans = Math.max(ans, Math.max(left[i], right[i]) + 1);
        }

        return ans;
    }
}   