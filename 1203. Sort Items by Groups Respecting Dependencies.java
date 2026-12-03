class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        int gid = m;
        for (int i = 0; i < n; ++i) {
            if (group[i] == -1) {
                group[i] = gid++;
            }
        }
        int G = gid;

        List<Integer>[] itemAdj = new ArrayList[n];
        for (int i = 0; i < n; ++i) itemAdj[i] = new ArrayList<>();
        List<Integer>[] groupAdj = new ArrayList[G];
        for (int i = 0; i < G; ++i) groupAdj[i] = new ArrayList<>();

        for (int cur = 0; cur < n; ++cur) {
            int curG = group[cur];
            for (int pre : beforeItems.get(cur)) {
                itemAdj[pre].add(cur);
                int preG = group[pre];
                if (preG != curG) {
                    groupAdj[preG].add(curG);
                }
            }
        }

        List<Integer> groupOrder = topoDFS(groupAdj, G);
        if (groupOrder.isEmpty()) return new int[0];
        List<Integer> itemOrder = topoDFS(itemAdj, n);
        if (itemOrder.isEmpty()) return new int[0];

        List<Integer>[] itemsInGroup = new ArrayList[G];
        for (int i = 0; i < G; ++i) itemsInGroup[i] = new ArrayList<>();
        for (int it : itemOrder) {
            itemsInGroup[group[it]].add(it);
        }

        int[] ans = new int[n];
        int idx = 0;
        for (int g : groupOrder) {
            for (int it : itemsInGroup[g]) {
                ans[idx++] = it;
            }
        }
        return ans;
    }

    private List<Integer> topoDFS(List<Integer>[] adj, int N) {
        final int UNVISITED = 0, VISITING = 1, DONE = 2;
        int[] state = new int[N];
        List<Integer> order = new ArrayList<>(N);
        int[] stNode = new int[N];
        int[] stIdx = new int[N];

        for (int s = 0; s < N; ++s) {
            if (state[s] != UNVISITED) continue;
            int top = 0;
            stNode[top] = s;
            stIdx[top] = 0;

            while (top >= 0) {
                int v = stNode[top];
                int idx = stIdx[top];
                if (state[v] == UNVISITED) {
                    state[v] = VISITING;
                }
                if (idx < adj[v].size()) {
                    int nb = adj[v].get(idx);
                    stIdx[top]++;
                    if (state[nb] == UNVISITED) {
                        top++;
                        stNode[top] = nb;
                        stIdx[top] = 0;
                    } else if (state[nb] == VISITING) {
                        return Collections.emptyList();
                    }
                } else {
                    state[v] = DONE;
                    order.add(v);
                    top--;
                }
            }
        }
        Collections.reverse(order);
        return order;
    }
}