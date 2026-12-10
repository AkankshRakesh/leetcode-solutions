class Solution {
public:
    vector<int> arrayChange(vector<int>& nums, vector<vector<int>>& operations) {
        int mx = operations[0][0];

        for (auto& op : operations) {
            mx = max(op[0], mx);
            mx = max(op[1], mx);
        }

        for (int num : nums) mx = max(mx, num);

        vector<int> indexArr(mx + 1, -1);

        for (int i = 0; i < nums.size(); i++) {
            indexArr[nums[i]] = i;
        }

        for (auto& op : operations) {
            int index = indexArr[op[0]];
            indexArr[op[0]] = -1;
            indexArr[op[1]] = index;
        }

        for (int i = 0; i <= mx; i++) {
            if (indexArr[i] >= 0) {
                nums[indexArr[i]] = i;
            }
        }

        return nums;
    }
};