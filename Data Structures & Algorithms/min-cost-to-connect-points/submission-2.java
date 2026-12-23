class Solution {
    public int minCostConnectPoints(int[][] points) {
        PriorityQueue<Map.Entry<Integer, Integer>> minHeap = new PriorityQueue<>(Map.Entry.comparingByKey());
        minHeap.offer(Map.entry(0, 0));
        int n = points.length;

        HashSet<Integer> visited = new HashSet<>();

        int cost = 0;
        while(!minHeap.isEmpty()) {
            Map.Entry<Integer, Integer> entry = minHeap.poll();
            if(visited.contains(entry.getValue())) {
                continue;
            }
            int[] pointA = points[entry.getValue()];
            cost += entry.getKey();
            visited.add(entry.getValue());
            if(visited.size() == n) {
                return cost;
            }
            for(int i = 0; i < n; i++) {
                if(!visited.contains(i)) {
                    int[] pointB = points[i];
                    int distance = Math.abs(pointB[0] - pointA[0]) + Math.abs(pointB[1] - pointA[1]);
                    minHeap.offer(Map.entry(distance, i));
                }
            }
        }
        return cost;
    }
}
