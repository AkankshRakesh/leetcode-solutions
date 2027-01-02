class Solution {
    public long findPermutationDifference(String s, String t) {
        ArrayList<Stack<Integer>> index = new ArrayList<>();
        for(int i = 0; i < 26; i++){
            index.add(new Stack<Integer>());
        }

        for(int i = t.length() - 1; i >= 0; i--){
            index.get(t.charAt(i) - 'a').push(i);
        }

        long ans = 0;
        for(int i = 0; i < s.length(); i++){
            ans += Math.abs(i - index.get(s.charAt(i) - 'a').pop());
        }

        return ans;
    }
}