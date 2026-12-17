class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;
        int[] left = new int[n];
        int[] right = new int[n];
        int[] leftDiff = new int[n];
        int[] rightDiff = new int[n];
        right[n - 1] = 1;
        int curr = 2;
        int currDiff = nums[n - 1] - nums[n - 2];

        for (int i = n - 2; i >= 0; i--) {
            if(i == n - 2 || currDiff != nums[i + 1] - nums[i]) {
                curr = 2;
                currDiff = nums[i + 1] - nums[i];
            } else {
                curr++;
            }

            right[i] = curr;
            rightDiff[i] = currDiff;
        }
        // for(int i = 0; i < nums.length; i++){
        //     System.out.print(right[i] + " ");
        // }
        // System.out.println();

        left[0] = 1;
        curr = 2;
        currDiff = nums[1] - nums[0];

        for (int i = 1; i < n; i++) {
            if(i == 1 || currDiff != nums[i] - nums[i - 1]) {
                curr = 2;
                currDiff = nums[i] - nums[i - 1];
            } else {
                curr++;
            }

            left[i] = curr;
            leftDiff[i] = currDiff;
        }

        // for(int i = 0; i < nums.length; i++){
        //     System.out.print(left[i] + " ");
        // }
        // System.out.println();
        

        int ans = 1;

        for (int i = 0; i < n; i++) {
            ans = Math.max(ans, left[i]);
        }

        if(ans == n) return n;

        ans++;
        
        for (int i = 1; i < n - 1; i++) {

            int diff = nums[i + 1] - nums[i - 1];

            if(diff % 2 != 0) continue;

            diff /= 2;

            if (leftDiff[i - 1] == diff) {
                ans = Math.max(ans, left[i - 1] + 2);
            }

            if (rightDiff[i + 1] == diff) {
                ans = Math.max(ans, right[i + 1] + 2);
            }

            if (leftDiff[i - 1] == diff &&
                rightDiff[i + 1] == diff) {
                ans = Math.max(ans,
                    left[i - 1] + right[i + 1] + 1);
            }
        }

        return ans;
    }
}  