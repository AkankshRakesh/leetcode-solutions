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
            if (parent[n] != n) return parent[n] = find(parent[n]);
            return n;
        }

        void unite(int x, int y) {
            int p1 = find(x);
            int p2 = find(y);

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
        }
    };

public:
    string smallestStringWithSwaps(string s, vector<vector<int>>& pairs) {
        int n = s.length();
        DSU dsu(n);

        for (auto& pair : pairs) {
            dsu.unite(pair[0], pair[1]);
        }

        vector<priority_queue<char, vector<char>, greater<char>>> pqArrChar(n);
        vector<priority_queue<int, vector<int>, greater<int>>> pqArrIndex(n);

        for (int i = 0; i < n; i++) {
            pqArrChar[i] = priority_queue<char, vector<char>, greater<char>>();
            pqArrIndex[i] = priority_queue<int, vector<int>, greater<int>>();
        }

        for (int i = 0; i < n; i++) {
            int parent = dsu.find(i);
            pqArrChar[parent].push(s[i]);
            pqArrIndex[parent].push(i);
        }

        string ans = s;

        for (int i = 0; i < n; i++) {
            while (!pqArrChar[i].empty()) {
                char smallestChar = pqArrChar[i].top();
                pqArrChar[i].pop();

                int smallestIndex = pqArrIndex[i].top();
                pqArrIndex[i].pop();

                ans[smallestIndex] = smallestChar;
            }
        }

        return ans;
    }
};