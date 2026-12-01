class Solution {
    public int lastStoneWeight(int[] stones) {
        PriorityQueue<Integer> stack = new PriorityQueue<>((a,b) -> (b - a));

        for(int stone : stones) {
            stack.offer(stone);
        }

        while(stack.size() > 1) {
            int x = stack.poll();
            int y = stack.poll();

            if(x == y) {
                continue;
            } else if(x > y) {
                stack.offer(x-y);
            }
        }
        return stack.isEmpty() ? 0 : stack.peek();
    }
}
