class Solution {
    public List<Integer> topoSort(List<List<Integer>> adj, int[] deg) {
        Queue<Integer> q = new ArrayDeque<>();
        for (int i = 0; i < deg.length; i++) {
            if (deg[i] == 0) q.offer(i);
        }
        List<Integer> res = new ArrayList<>();
        while(!q.isEmpty()) {
            int u = q.poll();
            res.add(u);
            for (int v : adj.get(u)) {
                if (--deg[v] == 0) q.offer(v);
            }
        }
        return res.size() == deg.length ? res : new ArrayList<>();
    }

    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) group[i] = m++;
        }
        List<List<Integer>> adj = new ArrayList<>();
        List<List<Integer>> gAdj = new ArrayList<>();
        for (int i = 0; i < n; i++) adj.add(new ArrayList<>());
        for (int i = 0; i < m; i++) gAdj.add(new ArrayList<>());
        int[] deg = new int[n];
        int[] gDeg = new int[m];
        for (int i = 0; i < n; i++) {
            for (int p : beforeItems.get(i)) {
                adj.get(p).add(i);
                deg[i]++;
                if (group[p] != group[i]) {
                    gAdj.get(group[p]).add(group[i]);
                    gDeg[group[i]]++;
                }
            }
        }
        List<Integer> iOrd = topoSort(adj, deg);
        if (iOrd.isEmpty()) return new int[0];
        List<Integer> gOrd = topoSort(gAdj, gDeg);
        if (gOrd.isEmpty()) return new int[0];
        List<List<Integer>> buckets = new ArrayList<>();
        for (int i = 0; i < m; i++) buckets.add(new ArrayList<>());
        for (int x : iOrd) buckets.get(group[x]).add(x);

        int[] ans = new int[n];
        int idx = 0;
        for (int g : gOrd) {
            for (int x : buckets.get(g)) {
                ans[idx++] = x;
            }
        }
        return ans;
    }
}
