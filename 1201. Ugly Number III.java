class Solution {
    public long gcd(long a, long b){
        if(b == 0) return a;
        return gcd(b, a % b);
    }
    public long lcm(long a, long b){
        long gcdVal = gcd(a, b);
        return (a * b) / gcdVal;
    }
    public int nthUglyNumber(int n, int a, int b, int c) {
        long lcm1 = lcm(a, b);
        long lcm2 = lcm(b, c);
        long lcm3 = lcm(a, c);
        // long gcdVal = gcd(a, b);
        // gcdVal = gcd(gcdVal, c);
        long lcm4 = lcm(lcm(a, b), c);

        long left = 1, right = 2_000_000_001;
        while(left <= right){
            long mid = left + (right - left) / 2;
            long currAns = (mid / a) + (mid / b) + (mid / c) - (mid / lcm1) - (mid / lcm2) - (mid / lcm3) + (mid / lcm4);

            if(currAns < n){
                left = mid + 1;
            }
            else{
                right = mid - 1;
            }
        }

        return (int)left;
    }
}