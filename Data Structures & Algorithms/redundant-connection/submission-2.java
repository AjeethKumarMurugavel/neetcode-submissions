class Solution {
    public int[] findRedundantConnection(int[][] edges) {
        HashMap<Integer, Set<Integer>> adjList = new HashMap<>();
        for(int i = 1; i <= edges.length; i++) {
            adjList.put(i, new HashSet<>());
        }

        for(int[] edge : edges) {
            adjList.get(edge[0]).add(edge[1]);
            adjList.get(edge[1]).add(edge[0]);
        }
        int n = edges.length;
        for(int i = n-1; i >= 0; i--) {
            int[] edge = edges[i];
            adjList.get(edge[0]).remove(edge[1]);
            adjList.get(edge[1]).remove(edge[0]);
            HashSet<Integer> visited = new HashSet<>();
            boolean isValid = isValidTree(-1, 1, adjList, visited);
            if(isValid &&  visited.size() == n) {
                return edge;
            }
            adjList.get(edge[0]).add(edge[1]);
            adjList.get(edge[1]).add(edge[0]);
        }
        return edges[0];

    }

    public boolean isValidTree(int prev, int node, HashMap<Integer, Set<Integer>> adjList, HashSet<Integer> visited) {
        if(visited.contains(node)) {
            return false;
        }
        visited.add(node);
        for(int neighbours : adjList.get(node)) {
            if(neighbours == prev) {
                continue;
            }
            if(!isValidTree(node, neighbours, adjList, visited)) {
                return false;
            }
        }
        return true;
    }
}
