import java.util.*;

public class Bands {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextInt()) {
            sc.close();
            return;
        }

        int S = sc.nextInt();
        int b1x = sc.nextInt();
        int b1y = sc.nextInt();
        String path1 = sc.next();
        int b2x = sc.nextInt();
        int b2y = sc.nextInt();
        String path2 = sc.next();
        sc.close();

        System.out.println(check(S, b1x, b1y, path1, b2x, b2y, path2));
    }

    private static String check(int S, int s1x, int s1y, String path1, int s2x, int s2y, String path2) {
        if (!inside(s1x, s1y, S) || !inside(s2x, s2y, S)) return "Impossible";

        Map<String, Integer> times1 = buildTimes(S, s1x, s1y, path1);
        Map<String, Integer> times2 = buildTimes(S, s2x, s2y, path2);

        int top1 = 0;
        int top2 = 0;

        for (String cell : times1.keySet()) {
            if (times2.containsKey(cell)) {
                int t1 = times1.get(cell);
                int t2 = times2.get(cell);
                if (t1 == t2) return "Impossible";
                if (t1 < t2) top2++; // band2 arrives later -> band2 on top
                else top1++;          // band1 arrives later -> band1 on top
            }
        }

        if (top1 > 0 && top2 > 0) return "Impossible";
        return String.valueOf(Math.max(top1, top2));
    }

    private static Map<String, Integer> buildTimes(int S, int sx, int sy, String path) {
        Map<String, Integer> map = new HashMap<>();
        int x = sx, y = sy;
        map.put(key(x, y), 0); // starting cell at time 0
        for (int i = 0; i < path.length(); i++) {
            char c = path.charAt(i);
            int nx = x, ny = y;
            if (c == 'l') ny = y - 1;
            else if (c == 'r') ny = y + 1;
            else if (c == 'u') nx = x - 1;
            else if (c == 'd') nx = x + 1;

            if (inside(nx, ny, S)) {
                x = nx;
                y = ny;
            }
            int time = i + 1;
            map.putIfAbsent(key(x, y), time); // record first visit time only
        }
        return map;
    }

    private static boolean inside(int x, int y, int S) {
        return x >= 0 && x < S && y >= 0 && y < S;
    }

    private static String key(int x, int y) {
        return x + "," + y;
    }
}
