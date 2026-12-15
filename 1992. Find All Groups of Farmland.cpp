class Solution {
public:
    vector<int> expandBfs(vector<vector<int>>& land, int i, int j, vector<vector<bool>>& visited) {
        int n = land.size(), m = land[0].size();
        queue<vector<int>> q;
        q.push({i, j});
        vector<int> ans = q.front();

        while (!q.empty()) {
            vector<int> coords = q.front();
            q.pop();

            int x = coords[0];
            int y = coords[1];

            if (x + 1 < n && !visited[x + 1][y] && land[x + 1][y] == 1) {
                q.push({x + 1, y});
                visited[x + 1][y] = true;
            }

            if (y + 1 < m && !visited[x][y + 1] && land[x][y + 1] == 1) {
                q.push({x, y + 1});
                visited[x][y + 1] = true;
            }

            if (q.empty()) ans = coords;
        }

        return ans;
    }

    vector<vector<int>> findFarmland(vector<vector<int>>& land) {
        int n = land.size(), m = land[0].size();
        vector<vector<int>> arr;
        vector<vector<bool>> visited(n, vector<bool>(m, false));

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (land[i][j] == 1 && !visited[i][j]) {
                    vector<int> last = expandBfs(land, i, j, visited);
                    arr.push_back({i, j, last[0], last[1]});
                }
            }
        }

        vector<vector<int>> ans(arr.size(), vector<int>(4));

        for (int i = 0; i < arr.size(); i++) {
            ans[i][0] = arr[i][0];
            ans[i][1] = arr[i][1];
            ans[i][2] = arr[i][2];
            ans[i][3] = arr[i][3];
        }

        return ans;
    }
};