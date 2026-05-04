import java.util.HashMap;
import java.util.PriorityQueue;

class FoodRatings {
    private static class Pair {
        String food;
        int rating;
        Pair(String food, int rating) { this.food = food; this.rating = rating; }
    }

    HashMap<String, String> foodToCuisine = new HashMap<>();
    HashMap<String, Integer> foodToRating = new HashMap<>();
    HashMap<String, PriorityQueue<Pair>> cuisinePQ = new HashMap<>();

    public FoodRatings(String[] foods, String[] cuisines, int[] ratings) {
        for (int i = 0; i < foods.length; i++) {
            String f = foods[i];
            String c = cuisines[i];
            int r = ratings[i];

            foodToCuisine.put(f, c);
            foodToRating.put(f, r);

            cuisinePQ.putIfAbsent(c, new PriorityQueue<>((a, b) -> {
                if (b.rating != a.rating) return b.rating - a.rating;   // higher rating first
                return a.food.compareTo(b.food);                        // tie → lexicographically smaller
            }));

            cuisinePQ.get(c).offer(new Pair(f, r));
        }
    }

    public void changeRating(String food, int newRating) {
        String c = foodToCuisine.get(food);
        foodToRating.put(food, newRating);              // update current rating
        cuisinePQ.get(c).offer(new Pair(food, newRating)); // push new entry (lazy)
    }

    public String highestRated(String cuisine) {
        PriorityQueue<Pair> pq = cuisinePQ.get(cuisine);
        // remove stale entries
        while (!pq.isEmpty()) {
            Pair top = pq.peek();
            int current = foodToRating.get(top.food);
            if (top.rating == current) return top.food; // valid
            pq.poll(); // stale — remove and check next
        }
        return ""; // as per constraints this shouldn't happen
    }
}
