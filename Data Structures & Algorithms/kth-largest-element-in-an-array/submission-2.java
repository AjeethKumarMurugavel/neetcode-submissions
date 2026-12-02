class Solution {
    public int findKthLargest(int[] nums, int k) {
        if(k > nums.length || k == 0) {
            return 0;
        }
        PriorityQueue<Integer> queue = new PriorityQueue<Integer>();

        for(int num : nums) {
            queue.offer(num);
        }

        while(queue.size() > k) {
            queue.poll();
        }

        return queue.peek();
    }
}
