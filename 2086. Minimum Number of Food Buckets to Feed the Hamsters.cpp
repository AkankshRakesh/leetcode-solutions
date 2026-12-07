class Solution {
public:
    int dfs(string& s, int index, int mustPlace, int lastPlaced,
            vector<vector<vector<int>>>& dp) {
        if (index >= s.length()) {
            if (mustPlace == 1) return INT_MAX;
            return 0;
        }

        int res = 0;

        if (dp[index][mustPlace][lastPlaced] != -1)
            return dp[index][mustPlace][lastPlaced];

        if (s[index] == 'H' && mustPlace == 1) {
            return INT_MAX;
        }
        else if (s[index] == 'H') {
            if (lastPlaced == 1)
                res = dfs(s, index + 1, 0, 0, dp);
            else
                res = dfs(s, index + 1, 1, 0, dp);
        }
        else {
            if (mustPlace == 1) {
                int pick = dfs(s, index + 1, 0, 1, dp);
                if (pick != INT_MAX) pick++;
                res = pick;
            }
            else {
                int pick = dfs(s, index + 1, 0, 1, dp);
                if (pick != INT_MAX) pick++;

                int notPick = dfs(s, index + 1, 0, 0, dp);
                res = min(pick, notPick);
            }
        }

        return dp[index][mustPlace][lastPlaced] = res;
    }

    int minimumBuckets(string hamsters) {
        vector<vector<vector<int>>> dp(
            hamsters.length(),
            vector<vector<int>>(2, vector<int>(2, -1))
        );

        int res = dfs(hamsters, 0, 0, 0, dp);

        if (res == INT_MAX) return -1;
        return res;
    }   
};   