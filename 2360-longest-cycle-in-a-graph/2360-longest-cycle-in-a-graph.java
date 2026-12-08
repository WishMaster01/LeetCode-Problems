class Solution {
    int maxCycle = -1;

    public int longestCycle(int[] edges) {
        int n = edges.length;

        int[] visited = new int[n];    
        int[] depth = new int[n];

        for (int i = 0; i < n; i++) {
            if (visited[i] == 0) {
                dfs(i, edges, visited, depth, 0);
            }
        }    

        return maxCycle;
    }

    private void dfs(int node, int[] edges, int[] visited, int[] depth, int currDepth) {
        visited[node] = 1;
        depth[node] = currDepth;

        int next = edges[node];

        if (next != -1) {
            if (visited[next] == 0) {
                dfs(next, edges, visited, depth, currDepth + 1);
            }
            else if (visited[next] == 1) {
                int cycleLength = currDepth - depth[next] + 1;
                maxCycle = Math.max(maxCycle, cycleLength);
            }
        }

        visited[node] = 2;
    }
}