class Solution {
    public int swimInWater(int[][] grid) {
        int[][] result = new int[grid.length][grid[0].length];
        for (int[] row : result) {
            Arrays.fill(row, Integer.MAX_VALUE); // Fills every element with -1
        }
        dfs(0,0,0, grid, result);
        return result[grid.length-1][grid[0].length-1];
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
