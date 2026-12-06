class Solution {
    public void dfs(int node, HashMap<Integer, ArrayList<Integer>> adj, ArrayList<Integer> res){
        if(!adj.containsKey(node)){
            res.add(node);
            return;
        }

        // int size = adj.get(node).size() - 1;
        while(!adj.get(node).isEmpty()){
            int neig = adj.get(node).remove(adj.get(node).size() - 1);
            dfs(neig, adj, res);
        }

        res.add(node);
    }
    public int[][] validArrangement(int[][] pairs) {
        ArrayList<Integer> res = new ArrayList<>();
        HashMap<Integer, ArrayList<Integer>> adj = new HashMap<>();
        HashMap<Integer, Integer> outdeg = new HashMap<>();
        HashMap<Integer, Integer> indeg = new HashMap<>();
        HashMap<Integer, Boolean> visited = new HashMap<>();

        for(int[] pair : pairs){
            ArrayList<Integer> temp = adj.getOrDefault(pair[0], new ArrayList<>());
            temp.add(pair[1]);
            adj.put(pair[0], temp);

            outdeg.put(pair[0], outdeg.getOrDefault(pair[0], 0) + 1);
            indeg.put(pair[1], indeg.getOrDefault(pair[1], 0) + 1);
        }

        int start = pairs[0][0];
        for(Map.Entry<Integer, Integer> ele : outdeg.entrySet()){
            if(ele.getValue() - indeg.getOrDefault(ele.getKey(), 0) == 1){
                start = ele.getKey();
                break;
            }
        }

        dfs(start, adj, res);
        Collections.reverse(res);
        int[][] ans = new int[pairs.length][2];
        int index = 0;
        for(int i = 1; i < res.size(); i++){
            ans[index][0] = res.get(i - 1);
            ans[index][1] = res.get(i);
            index++;
        }

        return ans;
    }
}