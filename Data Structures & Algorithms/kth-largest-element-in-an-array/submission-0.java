class Solution {
    public int findKthLargest(int[] nums, int k) {
        if(k > nums.length || k == 0) {
            return 0;
        }
        PriorityQueue<Integer> queue = new PriorityQueue<Integer>((a,b) -> (b - a));

        for(int num : nums) {
            queue.offer(num);
        }

        while(queue.size() > (nums.length - k +1)) {
            queue.poll();
        }

        return queue.peek();
    }
}
