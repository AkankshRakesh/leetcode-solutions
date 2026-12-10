class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        int max = operations[0][0];
        for(int[] op : operations){
            max = Math.max(op[0], max);
            max = Math.max(op[1], max);
        }
        for(int num : nums) max = Math.max(max, num);

        int[] indexArr = new int[max + 1];
        Arrays.fill(indexArr, -1);
        for(int i = 0; i < nums.length; i++){
            indexArr[nums[i]] = i;
        }

        for(int[] op : operations){
            int index = indexArr[op[0]];
            indexArr[op[0]] = -1;
            indexArr[op[1]] = index;
        }

        for(int i = 0; i <= max; i++){
            if(indexArr[i] >= 0){
                nums[indexArr[i]] = i;
            }
        }

        return nums;
    }
}