class Solution {
    public boolean validTree(int n, int[][] edges) {
        HashMap<Integer, List<Integer>> adjMap = new HashMap<>();

        if(n == 1 && edges.length == 0) {
            return true;
        }

        for(int[] edge : edges) {
            adjMap.computeIfAbsent(edge[0], k -> new ArrayList<Integer>()).add(edge[1]);
            adjMap.computeIfAbsent(edge[1], k -> new ArrayList<Integer>()).add(edge[0]);
        }

        HashSet<Integer> visited = new HashSet<>();
        return dfs(0, -1, adjMap, visited) && visited.size() == n;
    }

    public boolean dfs(int node, int prev, HashMap<Integer, List<Integer>> adjMap, HashSet<Integer> visited) {
        if(!adjMap.containsKey(node)) {
            return false;
        }
        if(visited.contains(node)) {
            return false;
        }
        visited.add(node);
        for(int edge : adjMap.get(node)) {
            if(edge == prev) {
                continue;
            }
            if(!dfs(edge, node, adjMap, visited)) {
                return false;
            }
        }
        return true;
    }
}
