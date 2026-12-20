class Solution {
    public int countComponents(int n, int[][] edges) {

        List<Integer>[] adjList = new List[n];
        for(int i=0; i < n; i++) {
            adjList[i] = new ArrayList<>();
        }
        for(int[] edge : edges) {
            adjList[edge[0]].add(edge[1]);
            adjList[edge[1]].add(edge[0]);
        }

        boolean[] visited = new boolean[n];
        int noOfConnected = 0;
        for(int i=0; i < n; i++) {
            if(visited[i]) {
                continue;
            }
            noOfConnected++;
            dfs(i, adjList, visited);
        }
        return noOfConnected;
    }

    public void dfs(int node, List<Integer>[] adjList, boolean[] visited) {
        if(visited[node]) {
            return;
        }
        visited[node] = true;
        for(int neighbors : adjList[node]) {
            dfs(neighbors, adjList, visited);
        }
    }
}
