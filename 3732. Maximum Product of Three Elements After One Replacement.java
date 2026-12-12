class Solution {
    public long maxProduct(int[] nums) {
        // case 1 : 0 neg -> largest 3 nums
        // case 2 : 1 neg -> largest 3 abs nums
        long l = Long.MIN_VALUE, sl = Long.MIN_VALUE, tl = Long.MIN_VALUE;
        for(int num : nums){
            num = Math.abs(num);
            if(num >= l){
                tl = sl;
                sl = l;
                l = num;
            }
            else if(num >= sl){
                tl = sl;
                sl = num;
            }
            else if(num > tl) tl = num;
        }

        long ans = Math.max(l * sl * 1_00_000, l * sl * (-1_00_000));

        return ans;
    }   
}