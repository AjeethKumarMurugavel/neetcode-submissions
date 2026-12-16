class Solution {
    int[][] DIRS = new int[][] {{1, 0}, {-1, 0}, {0,1}, {0,-1}};
    public int orangesRotting(int[][] grid) {
        int rows = grid.length;
        int cols = grid[0].length;
        Deque<int[]> queue = new ArrayDeque<>();

        int total = 0;
        for(int x = 0; x < rows; x++) {
            for(int y = 0; y < cols; y++) {
                if(grid[x][y] == 2) {
                    queue.add(new int[]{x, y});
                }
                if(grid[x][y] == 2 || grid[x][y] == 1) {
                    total++;
                }
            }
        }
        if(total == 0) {
            return 0;
        }

        int timeTaken = -1;
        while(!queue.isEmpty()) {
            timeTaken++;
            int levelSize = queue.size();
            for(int entry = 0; entry < levelSize; entry++) {
                int[] index = queue.poll();
                total--;
                for(int[] d : DIRS) {
                    int[] next = new int[]{index[0] + d[0], index[1] + d[1]};
                    if(next[0] >= 0 && next[0] < rows && next[1] >= 0 && next[1] < cols && grid[next[0]][next[1]] == 1) {
                        grid[next[0]][next[1]] = 2;
                        queue.add(next);
                    }
                }
            }
        }
        return total == 0 ? timeTaken : -1;

    }
}
