class Solution {
    public int[] expandBfs(int[][] land, int i, int j, boolean[][] visited){
        int n = land.length, m = land[0].length;
        Queue<int[]> q = new LinkedList<>();
        q.offer(new int[]{i, j});
        int[] ans = q.peek();

        while(!q.isEmpty()){
            int[] coords = q.poll();
            int x = coords[0];
            int y = coords[1];

            if(x + 1 < n && !visited[x + 1][y] && land[x + 1][y] == 1){
                q.offer(new int[]{x + 1, y});
                visited[x + 1][y] = true;
            }
            if(y + 1 < m && !visited[x][y + 1] && land[x][y + 1] == 1){
                q.offer(new int[]{x, y + 1});
                visited[x][y + 1] = true;
            }

            if(q.isEmpty()) ans = coords;
        }

        return ans;
    } 
    public int[][] findFarmland(int[][] land) {
        int n = land.length, m = land[0].length;
        ArrayList<int[]> arr = new ArrayList<>();
        boolean[][] visited = new boolean[n][m];

        for(int i = 0; i < n; i++){
            for(int j = 0; j < m; j++){
                if(land[i][j] == 1 && !visited[i][j]){
                    int[] last = expandBfs(land, i, j, visited);
                    arr.add(new int[]{i, j, last[0], last[1]});
                }
            }
        }

        int[][] ans = new int[arr.size()][4];
        for(int i = 0; i < arr.size(); i++){
            ans[i][0] = arr.get(i)[0];
            ans[i][1] = arr.get(i)[1];
            ans[i][2] = arr.get(i)[2];
            ans[i][3] = arr.get(i)[3];
        }

        return ans;
    }
}