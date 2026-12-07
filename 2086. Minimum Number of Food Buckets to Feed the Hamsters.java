class Solution {
    public int dfs(String s, int index, int mustPlace, int lastPlaced, int[][][] dp){
        if(index >= s.length()){
            if(mustPlace == 1) return Integer.MAX_VALUE;
            return 0;
        }

        int res = 0;
        if(dp[index][mustPlace][lastPlaced] != -1) return dp[index][mustPlace][lastPlaced];

        if(s.charAt(index) == 'H' && mustPlace == 1) return Integer.MAX_VALUE;
        else if(s.charAt(index) == 'H'){
            if(lastPlaced == 1) res = dfs(s, index + 1, 0, 0, dp);
            else res = dfs(s, index + 1, 1, 0, dp);
        }
        else{
            if(mustPlace == 1){
                int pick = dfs(s, index + 1, 0, 1, dp);
                if(pick != Integer.MAX_VALUE) pick++;
                res = pick;
            }
            else{
                int pick = dfs(s, index + 1, 0, 1, dp);
                if(pick != Integer.MAX_VALUE) pick++;
                int notPick = dfs(s, index + 1, 0, 0, dp);
                res = Math.min(pick, notPick);
            }
        }    
        return dp[index][mustPlace][lastPlaced] = res;
    }
    public int minimumBuckets(String hamsters) {
        int[][][] dp = new int[hamsters.length()][2][2];
        for(int i = 0; i < hamsters.length(); i++){
            for(int j = 0; j < 2; j++) Arrays.fill(dp[i][j], -1);
        }

        int res = dfs(hamsters, 0, 0, 0, dp);
        if(res == Integer.MAX_VALUE) return -1;
        return res;
    }
}   