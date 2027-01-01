class Solution {
    public int[] eventualSafeNodes(int[][] graph) {
        int n = graph.length;
        int[] indegree = new int[n];
        ArrayList<ArrayList<Integer>> revAdj = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            revAdj.add(new ArrayList<>());
        }

        // graph[i] already contains all neighbors of i (i -> it)
        for (int i = 0; i < n; i++) {
            for (int it : graph[i]) {
                revAdj.get(it).add(i); // Reverse edge: it -> i
                indegree[i]++;
            }
        }

        Queue<Integer> queue = new LinkedList<>();
        for (int i = 0; i < n; i++) {
            if (indegree[i] == 0) {
                queue.add(i);
            }
        }

        List<Integer> safeNodes = new ArrayList<>();
        while (!queue.isEmpty()) {
            int node = queue.poll();
            safeNodes.add(node);

            for (int it : revAdj.get(node)) {
                indegree[it]--;
                if (indegree[it] == 0) {
                    queue.add(it);
                }
            }
        }

        // Must SORT ascending
        Collections.sort(safeNodes);

        // Convert List<Integer> to int[]
        int[] result = new int[safeNodes.size()];
        for (int i = 0; i < safeNodes.size(); i++) {
            result[i] = safeNodes.get(i);
        }
        return result;
    }
}
