class Solution {
public:
    int minimumAverageDifference(vector<int>& nums) {
        int n = nums.size();
        vector<long long> suffix(n, 0);

        for (int i = n - 2; i >= 0; i--) {
            long long next = i + 2 < n ? suffix[i + 2] : 0;
            suffix[i] = suffix[i + 1] + nums[i + 1];
        }

        long long currSum = 0;
        long long minAvg = LLONG_MAX;
        int ans = 0;

        for (int i = 0; i < n; i++) {
            currSum += nums[i];
            long long left = currSum / (i + 1);
            long long right = i == n - 1 ? 0 : suffix[i] / (n - i - 1);

            long long diff = (long long)abs(left - right);

            if (diff < minAvg) {
                minAvg = diff;
                ans = i;
            }
        }

        return ans;
    }
};