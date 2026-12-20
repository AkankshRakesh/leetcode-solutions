class Solution {
public:
    long long subArrayRanges(vector<int>& nums) {
        long long ans = 0;

        for (int i = 0; i < nums.size(); i++) {
            stack<int> minSt;
            stack<int> maxSt;

            for (int j = i; j < nums.size(); j++) {
                while (!minSt.empty() && minSt.top() > nums[j])
                    minSt.pop();

                if (minSt.empty())
                    minSt.push(nums[j]);

                while (!maxSt.empty() && maxSt.top() < nums[j])
                    maxSt.pop();

                if (maxSt.empty())
                    maxSt.push(nums[j]);

                ans += (maxSt.top() - minSt.top());
            }
        }

        return ans;
    }
};