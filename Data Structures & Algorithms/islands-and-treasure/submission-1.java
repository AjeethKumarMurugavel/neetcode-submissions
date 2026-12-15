class Solution {
    static int[][] DIRS = new int[][] {{0, 1}, {0, -1}, {1, 0}, {-1,0}};
    static int INF = Integer.MAX_VALUE;
    public void islandsAndTreasure(int[][] grid) {
        int rows = grid.length;
        int cols = grid[0].length;

        Deque<int[]> queue = new ArrayDeque<>();

        for(int i=0; i < rows; i++) {
            for(int j=0; j < cols; j++) {
                if(grid[i][j] == 0) {
                    queue.add(new int[] {i, j});
                }
            }
        }

        while(!queue.isEmpty()) {
            int[] curr = queue.poll();
            for(int[] d : DIRS) {
                int[] newVert = new int[] {curr[0]+d[0], curr[1]+d[1]};
                if(newVert[0] >= 0 && newVert[0] < rows && newVert[1] >= 0 && newVert[1] < cols &&  grid[newVert[0]][newVert[1]] == INF) {
                    grid[newVert[0]][newVert[1]] = 1 + grid[curr[0]][curr[1]];
                    queue.add(newVert);
                }
            }
        }
    }
}
