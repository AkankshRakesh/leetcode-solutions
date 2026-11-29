class Solution {
    class DSU{
        int[] parent;
        int[] rank;
        public DSU(int n){
            parent = new int[n];
            rank = new int[n];

            for(int i = 0; i < n; i++) parent[i] = i;
        }

        public int find(int n){
            if(parent[n] != n) return find(parent[n]);
            return n;
        }

        public boolean union(int x, int y, int[][] restrictions){
            int p1 = find(x);
            int p2 = find(y);

            // if(p1 == p2) return false;
            int p1Parent = parent[p1];
            int p2Parent = parent[p2];
            int p1Rank = rank[p1];
            int p2Rank = rank[p2];

            if(rank[p1] < rank[p2]){
                parent[p1] = p2;
            }
            else if(rank[p1] > rank[p2]){
                parent[p2] = p1;
            }
            else{
                parent[p2] = p1;
                rank[p1]++;
            }

            for(int[] conn : restrictions){
                if(find(conn[0]) == find(conn[1])){
                    parent[p1] = p1Parent;
                    parent[p2] = p2Parent;
                    rank[p1] = p1Rank;
                    rank[p2] = p2Rank;
                    return false;
                }
            }

            return true;
        }
    }
    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        DSU dsu = new DSU(n);

        boolean[] ans = new boolean[requests.length];
        int index = 0;
        for(int[] request : requests){
            ans[index++] = dsu.union(request[0], request[1], restrictions);
        }

        return ans;
    }
}