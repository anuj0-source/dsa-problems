import java.util.*;

class Main {
    public static void main(String[] args) {

        Twitter twitter = new Twitter();

        // User 1 posts 11 tweets
        twitter.postTweet(1, 1);
        twitter.postTweet(1, 2);
        twitter.postTweet(1, 3);
        twitter.postTweet(1, 4);
        twitter.postTweet(1, 5);
        twitter.postTweet(1, 6);
        twitter.postTweet(1, 7);
        twitter.postTweet(1, 8);
        twitter.postTweet(1, 9);
        twitter.postTweet(1, 10);
        twitter.postTweet(1, 11);

        // User 2 follows user 1
        twitter.follow(2, 1);

        // Get news feed of user 2
        List<Integer> feed = twitter.getNewsFeed(2);

        System.out.println("News Feed of User 2:");
        System.out.println(feed);
        System.out.println("Feed size = " + feed.size());

        while (true){
            System.out.println("hello");
        }
    }
}
public class Twitter {
    Map<Integer, Set<Pair>> post = new HashMap<>();
    Map<Integer, PriorityQueue<Pair>> feed = new HashMap<>();
    Map<Integer, Set<Integer>> followers = new HashMap<>();

    int time;

    public Twitter() {
        time = 0;
    }

    public void postTweet(int userId, int tweetId) {
        time++;
        if (!post.containsKey(userId)) {

            post.put(userId, new HashSet<>());

        }

        post.get(userId).add(new Pair(userId, tweetId, time));

        if (!followers.containsKey(userId)) {
            followers.put(userId, new HashSet<>());
        }

        followers.get(userId).add(userId);

        for (int u : followers.get(userId)) {
            if (!feed.containsKey(u)) {
                feed.put(u, new PriorityQueue<>(Collections.reverseOrder()));
            }

            feed.get(u).add(new Pair(userId, tweetId, time));

        }

    }

    public List<Integer> getNewsFeed(int userId) {
        if(!feed.containsKey(userId)) return new ArrayList<>();

        PriorityQueue<Pair> pq = feed.get(userId);
        List<Pair> temp = new ArrayList<>();
        List<Integer> ans = new ArrayList<>();
        int size = pq.size();
        for (int i = 0; i < size; i++) {
            temp.add(pq.poll());
            if (i == 9)
                break;
        }

        for (Pair p : temp) {
            ans.add(p.tweetId);
            pq.add(p);
        }

        return ans;
    }

    public void follow(int followerId, int followeeId) {
        if (!followers.containsKey(followeeId)) {
            followers.put(followeeId, new HashSet<>());
        }
        if(followers.get(followeeId).contains(followerId)) return;


        followers.get(followeeId).add(followerId);

        if (post.containsKey(followeeId)) {
            if (!feed.containsKey(followerId)) {
                feed.put(followerId, new PriorityQueue<>(Collections.reverseOrder()));
            }
            Set<Pair> ts = post.get(followeeId);
            PriorityQueue<Pair> tpq = feed.get(followerId);

            tpq.addAll(ts);
        }

    }

    public void unfollow(int followerId, int followeeId) {

        followers.get(followeeId).remove(followerId);

        List<Pair> temp = new ArrayList<>();
        PriorityQueue<Pair> tpq = feed.get(followerId);

        while (!tpq.isEmpty()) {
            temp.add(tpq.poll());
        }

        for (Pair p : temp) {
            if (p.userId != followeeId)
                tpq.add(p);
        }

    }
}

class Pair implements Comparable<Pair> {
    int userId;
    int tweetId;
    int time;

    Pair(int userId, int t, int time) {
        this.userId = userId;
        tweetId = t;
        this.time = time;
    }

    public int compareTo(Pair p) {
        return Integer.compare(this.time, p.time);
    }
}