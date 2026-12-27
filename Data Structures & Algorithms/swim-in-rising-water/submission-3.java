class Solution {
    static int[][] DIR = new int[][] {
        {1, 0},
        {-1, 0},
        {0, 1},
        {0, -1},
    };
    public int swimInWater(int[][] grid) {
        int n = grid.length;

        PriorityQueue<int[]> minHeap = new PriorityQueue<>((a, b) -> (a[0] - b[0]));
        HashSet<Integer> visited = new HashSet<Integer>();

        minHeap.offer(new int[] {grid[0][0], 0, 0});
        visited.add(0);

        while(!minHeap.isEmpty()) {
            int[] popped = minHeap.poll();

            if(popped[1] == n-1 && popped[2] == n-1) {
                return popped[0];
            }
            for(int[] dir : DIR) {
                int newRow = popped[1] + dir[0];
                int newCol = popped[2] + dir[1];
                int key = (newRow * n) + newCol;

                if(newRow < 0 || newRow >= n || newCol < 0 || newCol >= n || visited.contains(key)) {
                    continue;
                }
                visited.add(key);
                int maxHeight = Math.max(popped[0], grid[newRow][newCol]);
                minHeap.offer(new int[] {maxHeight, newRow, newCol});
            }
        }
        return 0;

        // int[][] result = new int[grid.length][grid[0].length];
        // for (int[] row : result) {
        //     Arrays.fill(row, Integer.MAX_VALUE); // Fills every element with -1
        // }
        // dfs(0,0,0, grid, result);
        // return result[grid.length-1][grid[0].length-1];
    }

    public void dfs(int x, int y, int cost, int[][] grid, int[][] result) {
        if(x < 0 || x >= grid.length || y < 0 || y >= grid[0].length) {
            return;
        }
        cost = Math.max(cost, grid[x][y]);
        if (cost >= result[x][y]) return;  
        result[x][y] = cost;
        dfs(x+1, y, cost, grid, result);
        dfs(x, y+1, cost, grid, result);
        dfs(x-1, y, cost, grid, result);
        dfs(x, y-1, cost, grid, result);
    }
}
