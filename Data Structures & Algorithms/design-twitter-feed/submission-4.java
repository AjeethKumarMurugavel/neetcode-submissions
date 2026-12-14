class Twitter {

    HashMap<Integer, HashSet<Integer>> followers;
    HashMap<Integer, List<Integer>> tweets;
    HashMap<Integer, Integer> tweetsTime;
    int count;
    public Twitter() {
        followers = new HashMap<>();
        tweets = new HashMap<>();
        tweetsTime = new HashMap<>();
    }
    
    public void postTweet(int userId, int tweetId) {
        tweets.computeIfAbsent(userId, k -> new ArrayList<>()).add(tweetId);
        tweetsTime.put(tweetId, count++);
    }
    
    public List<Integer> getNewsFeed(int userId) {
        PriorityQueue<Integer> userFeed = new PriorityQueue<>((a,b) -> (tweetsTime.get(a) - tweetsTime.get(b)));
        Set<Integer> foll = followers.get(userId);
        List<Integer> feeds = new ArrayList<>();
        if(foll == null) {
            foll = new HashSet<>();
        }
        Set<Integer> follCopy = new HashSet<>(foll);
        follCopy.add(userId);
        for(int f : follCopy) {
            if(tweets.get(f) == null) {
                continue;
            }
            for(int feed : tweets.get(f)) {
                userFeed.offer(feed);
                if(userFeed.size() > 10) {
                    userFeed.poll();
                }
            }
        }
        Deque<Integer> deque = new ArrayDeque<>();
        while(!userFeed.isEmpty() && feeds.size() < 10) {
            deque.addFirst(userFeed.poll());
        }
        return new ArrayList<>(deque); 
        
    }
    
    public void follow(int followerId, int followeeId) {
        followers.computeIfAbsent(followerId, k -> new HashSet<>()).add(followeeId);
    }
    
    public void unfollow(int followerId, int followeeId) {
        HashSet<Integer> followees = followers.get(followerId);
        if(followees != null) {
            followees.remove(followeeId);
        }
    }
}
