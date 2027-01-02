class Solution {
    public int secondHighest(String s) {
        int l = -1, sl = -1;
        for(char ch : s.toCharArray()){
            if(ch <= '9' && ch >= '0'){
                int curr = ch - '0';
                if(curr > l){
                    sl = l;
                    l = curr;
                }
                else if(curr > sl && curr != l) sl = curr;
            }
        }

        return sl;
    }
}