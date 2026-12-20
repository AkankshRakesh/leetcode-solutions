class Solution {
    public long subArrayRanges(int[] nums) {
        long ans = 0;
        for(int i = 0; i < nums.length; i++){
            Stack<Integer> minSt = new Stack<>();
            Stack<Integer> maxSt = new Stack<>();

            for(int j = i; j < nums.length; j++){
                while(!minSt.isEmpty() && minSt.peek() > nums[j]) minSt.pop();
                if(minSt.isEmpty()) minSt.push(nums[j]);

                while(!maxSt.isEmpty() && maxSt.peek() < nums[j]) maxSt.pop();
                if(maxSt.isEmpty()) maxSt.push(nums[j]);

                // System.out.println(maxSt.peek() + " " + minSt.peek());

                ans += (maxSt.peek() - minSt.peek());
            }
        }

        return ans;
    }
}