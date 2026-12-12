class Solution {
public:
    long long maxProduct(vector<int>& nums) {
        long long l = LLONG_MIN, sl = LLONG_MIN, tl = LLONG_MIN;

        for (int num : nums) {
            num = abs(num);

            if (num >= l) {
                tl = sl;
                sl = l;
                l = num;
            }
            else if (num >= sl) {
                tl = sl;
                sl = num;
            }
            else if (num > tl) {
                tl = num;
            }
        }

        long long ans = max(l * sl * 100000, l * sl * (-100000));

        return ans;
    }
};