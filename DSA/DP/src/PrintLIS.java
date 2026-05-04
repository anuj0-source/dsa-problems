import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class PrintLIS {
    public static void main(String[] args) {
        int[] arr={9 ,8, 9, 7, 9, 10, 5, 2, 2};
        int n=arr.length;

        int[] parent=new int[n];


        int maxindx=0;
        int maxLen=0;

        int[] dp=new int[n];

        dp[n-1]=1;
        parent[n-1]=n-1;

        for(int i= n - 2; i >= 0; i--){
            int ele=arr[i];
            int max=0;
            parent[i]=i;

            for (int j= i+1; j < n; j++){
                if(ele < arr[j] && max < dp[j]){
                    max=dp[j];
                    parent[i]=j;
                }
            }

            dp[i]=max + 1;

            if(dp[i] >= maxLen){
                maxLen=dp[i];
                maxindx=i;
            }

        }

        List<Integer> lis=new ArrayList<>();

        int i=maxindx;
        while(i != parent[i]){
            lis.add(arr[i]);

            i=parent[i];
        }

        lis.add(arr[i]);

        System.out.println("LIS: "+lis);

    }
}
