class Solution {
    int[] dx = new int[]{0, 0, 1, -1};
    int[] dy = new int[]{1, -1, 0, 0};
    public int dfs(int[][] matrix, int i, int j, int[][] dp){
        if(dp[i][j] != -1) return dp[i][j];

        int res = 0;
        for(int k = 0; k < 4; k++){
            int x = i + dx[k];
            int y = j + dy[k];

            if(x < matrix.length && y < matrix[0].length && x >= 0 && y >= 0 && matrix[i][j] < matrix[x][y]) res = Math.max(res, dfs(matrix, x, y, dp));
        }

        return dp[i][j] = 1 + res;
    }
    public int longestIncreasingPath(int[][] matrix) {
        int[][] dp = new int[matrix.length][matrix[0].length];
        for(int i = 0; i < matrix.length; i++) Arrays.fill(dp[i], -1);
        
        int ans = 1;
        for(int i = 0; i < matrix.length; i++){
            for(int j = 0; j < matrix[0].length; j++){
                ans = Math.max(ans, dfs(matrix, i, j, dp));
            }
        }

        return ans;
    }
}