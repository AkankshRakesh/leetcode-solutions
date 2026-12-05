class Solution {
    public boolean dfs(int[] nums, int index, int[] buckets, int target){
        if(index >= nums.length) return true;

        boolean ans = false;
        for(int i = 0; i < buckets.length; i++){
            if(nums[index] + buckets[i] <= target){
                if(i > 0 && buckets[i] == buckets[i - 1]) continue;
                
                buckets[i] += nums[index];
                ans |= dfs(nums, index + 1, buckets, target);
                if(ans) return true;
                buckets[i] -= nums[index];
            }
        }

        return ans;
    }
    public boolean canPartitionKSubsets(int[] nums, int k) {  
        int sum = 0;
        for(int num : nums) sum += num;

        if(sum % k != 0) return false;
        sum /= k;

        Arrays.sort(nums);
        for (int i = 0; i < nums.length / 2; i++) {
            int temp = nums[i];
            nums[i] = nums[nums.length - 1 - i];
            nums[nums.length - 1 - i] = temp;
        }


        int[] buckets = new int[k];
        return dfs(nums, 0, buckets, sum);
    }
}