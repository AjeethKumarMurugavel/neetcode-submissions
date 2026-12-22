class Solution {
    public List<String> findItinerary(List<List<String>> tickets) {
        HashMap<String, PriorityQueue<String>> adjList = new HashMap<>();

        for(List<String> ticket : tickets) {
            String from = ticket.get(0);
            String to = ticket.get(1);
            adjList.computeIfAbsent(from, k -> new PriorityQueue<>()).add(to);
        }

        LinkedList<String> route = new LinkedList<>();
        search("JFK", adjList, route);
        return route;
    }

    public void search(String from, HashMap<String, PriorityQueue<String>> adjList, LinkedList<String> route){
        PriorityQueue<String> dests = adjList.get(from);
        while(dests != null && !dests.isEmpty()) {
            search(dests.poll(), adjList, route);
        }
        route.addFirst(from);
    }

    public boolean dfs(String from, HashMap<String, List<String>> adjList, List<String> result, int n) {
        if(result.size() == n) {
            return true;
        }
        if(adjList.get(from) == null) {
            return false;
        }

        for(int i=0; i < adjList.get(from).size(); i++) {
            if(i > 0 && adjList.get(from).get(i).equals(adjList.get(from).get(i-1))) {
                continue;
            }
            String to = adjList.get(from).get(i);
            result.add(to);
            adjList.get(from).remove(i);
            if(dfs(to, adjList, result, n)) {
                return true;
            }
            result.remove(result.size() - 1);
            adjList.get(from).add(i, to);
        }
        return false;
    }
}
