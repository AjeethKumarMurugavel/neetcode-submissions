class Solution {
    public int maxProduct(int[] nums) {
        int maxProduct = Integer.MIN_VALUE;
        int currMin = 1;
        int currMax = 1;
        for(int i = 0; i < nums.length; i++) {
            // if(nums[i] == 0) {
            //     currMin = 1;
            //     currMax = 1;
            //     maxProduct = 
            //     continue;
            // }
            int tmpMax = nums[i] * currMax;
            currMax = Math.max(Math.max(tmpMax, nums[i] * currMin), nums[i]);
            currMin = Math.min(Math.min(tmpMax, nums[i] * currMin), nums[i]);
            maxProduct = Math.max(maxProduct, currMax);

        }

        return maxProduct;
    }
}
