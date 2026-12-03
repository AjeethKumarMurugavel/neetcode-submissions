class Solution {
    public int leastInterval(char[] tasks, int n) {
        int[] freq = new int[26];
        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());
        for(char c : tasks){
            freq[c-'A']++;
        }
        for(int f : freq){
            if(f > 0){
                pq.offer(f);
            }
        }
        int total = 0;
        while(!pq.isEmpty()){
            List<Integer> store = new ArrayList<>();
            int time = n+1;
            int taskCount = 0;
            while(time-- > 0 && !pq.isEmpty()){
                int cF = pq.poll();
                if(cF > 1){
                    store.add(cF-1);
                }
                taskCount++;
            }
            store.forEach(pq :: offer);
            total += pq.isEmpty() ? taskCount : n+1;
        }
        return total;
    }
}