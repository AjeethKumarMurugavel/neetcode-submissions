class Solution {
    static int[][] directions = new int [][] {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
    public int maxAreaOfIsland(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;

        int maxArea = 0;
        for(int i = 0; i < m; i++) {
            for(int j=0; j<n; j++) {
                if(grid[i][j] != 0) {
                    maxArea = Math.max(maxArea, findIsland(i, j, grid));
                }
            }
        }
        return maxArea;
    }

    public int findIsland(int x, int y, int[][] grid) {
        if(x < 0 || x >= grid.length || y >= grid[0].length || y < 0) {
            return 0;
        }
        if(grid[x][y] != 1) {
            return 0;
        }

        int area = 1;
        grid[x][y] = 0;
        for(int[] d : directions) {
            area += findIsland(x + d[0], y + d[1], grid);
        }
        return area;
    }
}
