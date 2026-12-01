class Solution {
public:
    long long gcd(long long a, long long b) {
        if (b == 0) return a;
        return gcd(b, a % b);
    }

    long long lcm(long long a, long long b) {
        long long gcdVal = gcd(a, b);
        return (a * b) / gcdVal;
    }

    int nthUglyNumber(int n, int a, int b, int c) {
        long long lcm1 = lcm(a, b);
        long long lcm2 = lcm(b, c);
        long long lcm3 = lcm(a, c);
        long long lcm4 = lcm(lcm(a, b), c);

        long long left = 1, right = 2000000001LL;

        while (left <= right) {
            long long mid = left + (right - left) / 2;

            long long currAns = (mid / a) + (mid / b) + (mid / c)
                              - (mid / lcm1) - (mid / lcm2) - (mid / lcm3)
                              + (mid / lcm4);

            if (currAns < n) {
                left = mid + 1;
            }
            else {
                right = mid - 1;
            }
        }

        return (int)left;
    }
};