class Solution {
    class DSU {
        vector<int> parent;
        vector<int> rank;

    public:
        DSU(int n) {
            parent.resize(n);
            rank.resize(n, 0);

            for (int i = 0; i < n; i++) parent[i] = i;
        }

        int find(int n) {
            if (parent[n] != n) return find(parent[n]);
            return n;
        }

        bool unite(int x, int y, vector<vector<int>>& restrictions) {
            int p1 = find(x);
            int p2 = find(y);

            int p1Parent = parent[p1];
            int p2Parent = parent[p2];
            int p1Rank = rank[p1];
            int p2Rank = rank[p2];

            if (rank[p1] < rank[p2]) {
                parent[p1] = p2;
            }
            else if (rank[p1] > rank[p2]) {
                parent[p2] = p1;
            }
            else {
                parent[p2] = p1;
                rank[p1]++;
            }

            for (auto& conn : restrictions) {
                if (find(conn[0]) == find(conn[1])) {
                    parent[p1] = p1Parent;
                    parent[p2] = p2Parent;
                    rank[p1] = p1Rank;
                    rank[p2] = p2Rank;
                    return false;
                }
            }

            return true;
        }
    };

public:
    vector<bool> friendRequests(int n, vector<vector<int>>& restrictions,
                                vector<vector<int>>& requests) {
        DSU dsu(n);

        vector<bool> ans(requests.size());
        int index = 0;

        for (auto& request : requests) {
            ans[index++] = dsu.unite(request[0], request[1], restrictions);
        }

        return ans;
    }
};