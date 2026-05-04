import java.util.Scanner;

public class CutTheArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();
            int[] a = new int[n];
            for (int i = 0; i < n; i++) a[i] = sc.nextInt();

            int[] pref = new int[n + 1];
            for (int i = 0; i < n; i++) pref[i + 1] = pref[i] + a[i];

            boolean found = false;

            for (int l = 1; l <= n - 2 && !found; l++) {
                for (int r = l + 1; r <= n - 1 && !found; r++) {
                    int s1 = (pref[l] - pref[0]) % 3;
                    int s2 = (pref[r] - pref[l]) % 3;
                    int s3 = (pref[n] - pref[r]) % 3;

                    if ((s1 == s2 && s2 == s3) || (s1 != s2 && s2 != s3 && s1 != s3)) {
                        System.out.println(l + " " + r);
                        found = true;
                    }
                }
            }
            if (!found) {
                System.out.println("0 0");
            }
        }
        sc.close();
    }
}
