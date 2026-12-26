class Solution {
    public int minCostClimbingStairs(int[] cost) {
        int n1 = cost[1];
        int n2 = cost[0];

        for(int i = 2; i < cost.length; i++) {
            int curr = Math.min(n1, n2) + cost[i];
            n2 = n1;
            n1 = curr;
        }
        return Math.min(n1, n2);


    }
}
