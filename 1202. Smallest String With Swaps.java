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
            if(parent[n] != n) return parent[n] = find(parent[n]);
            return n;
        }

        public void union(int x, int y){
            int p1 = find(x);
            int p2 = find(y);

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
        }
    }
    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();
        DSU dsu = new DSU(n);
        for(List<Integer> pair : pairs){
            dsu.union(pair.get(0), pair.get(1));
        }
        
        PriorityQueue<Character>[] pqArrChar = new PriorityQueue[n];
        PriorityQueue<Integer>[] pqArrIndex = new PriorityQueue[n];
        for(int i = 0; i < n; i++){
            pqArrChar[i] = new PriorityQueue<>((a, b) -> Character.compare(a, b));
            pqArrIndex[i] = new PriorityQueue<>((a, b) -> Integer.compare(a, b));
        }

        for(int i = 0; i < n; i++){
            int parent = dsu.find(i);
            pqArrChar[parent].offer(s.charAt(i));
            pqArrIndex[parent].offer(i);
        }

        StringBuilder ans = new StringBuilder(s);

        for(int i = 0; i < n; i++){
            while(!pqArrChar[i].isEmpty()){
                char smallestChar = pqArrChar[i].poll();
                int smallestIndex = pqArrIndex[i].poll();

                ans.setCharAt(smallestIndex, smallestChar);
            }
        }

        return ans.toString();
    }
} 