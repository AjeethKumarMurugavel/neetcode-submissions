class Solution {
    int[][] DIRS = new int[][] {{1, 0}, {-1, 0}, {0,1}, {0,-1}};
    public int orangesRotting(int[][] grid) {
        int rows = grid.length;
        int cols = grid[0].length;
        Deque<int[]> queue = new ArrayDeque<>();

        int fresh = 0;
        for(int x = 0; x < rows; x++) {
            for(int y = 0; y < cols; y++) {
                if(grid[x][y] == 2) {
                    queue.add(new int[]{x, y});
                }
                if(grid[x][y] == 1) {
                    fresh++;
                }
            }
        }

        int timeTaken = 0;
        while(!queue.isEmpty() && fresh > 0) {
            timeTaken++;
            int levelSize = queue.size();
            for(int entry = 0; entry < levelSize; entry++) {
                int[] index = queue.poll();
                for(int[] d : DIRS) {
                    int[] next = new int[]{index[0] + d[0], index[1] + d[1]};
                    if(next[0] >= 0 && next[0] < rows && next[1] >= 0 && next[1] < cols && grid[next[0]][next[1]] == 1) {
                        fresh--;
                        grid[next[0]][next[1]] = 2;
                        queue.add(next);
                    }
                }
            }
        }
        return fresh == 0 ? timeTaken : -1;

    }
}
