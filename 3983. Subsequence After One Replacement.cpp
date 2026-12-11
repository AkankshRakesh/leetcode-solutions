class Solution {
    public boolean dfs(String s, String t, int i, int j, boolean rep, HashMap<StringBuilder, Boolean> dp){
        if(i >= s.length()) return true;
        if(j >= t.length()) return false;

        StringBuilder key = new StringBuilder();
        key.append(i).append("#").append(j).append(rep);

        if(dp.containsKey(key)) return dp.get(key);

        boolean res = false;
        if(s.charAt(i) != t.charAt(j)){
            if(rep) res = dfs(s, t, i + 1, j + 1, !rep, dp);
            res |= dfs(s, t, i, j + 1, rep, dp);
        }
        else res |= dfs(s, t, i + 1, j + 1, rep, dp);

        dp.put(key, res);

        return res;
    }
    public boolean canMakeSubsequence(String s, String t) {
        int a = 0, b = 0;
        
        for(int i = 0; i < t.length(); i++){
            char ch = t.charAt(i);
            
            int useRep = a + 1;
            if(b < s.length() && s.charAt(b) == ch) b++;
            b = Math.max(b, useRep);

            if(a < s.length() && s.charAt(a) == ch) a++;
        }

        return b >= s.length();
    }
}