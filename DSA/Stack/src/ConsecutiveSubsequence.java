import java.util.*;
public class ConsecutiveSubsequence {
    public static void main(String[] args) {
        int[] arr={1,2,2,3,10,10,10,4,4,4,5,7,7,2};
        int[] ans=remove(arr,2);
        print(ans);
    }
    static int[] remove(int[] arr,int k){
        int i=0;
        int n=arr.length;
        Stack<Pair> st=new Stack<>();

        while (i < n){
            int ele=arr[i];
            if(!st.isEmpty() && st.peek().num == ele){
                while (i < n && st.peek().num == arr[i]){
                    st.peek().count++;
                    i++;
                }
                if(st.peek().count >= k) st.pop();
            }else{
                st.push(new Pair(ele,1));
                i++;

            }
        }
        ArrayList<Integer> ans=new ArrayList<>();
        for(Pair p : st){
            for (int j = 0; j < p.count; j++) {
                ans.add(p.num);
            }
        }
        int[] a=new int[ans.size()];
        for (int j = 0; j < ans.size(); j++) {
            a[j]= ans.get(j);
        }
        return a;
    }
    static void print(int[] arr){
        for(int ele : arr){
            System.out.print(ele+" ");
        }
        System.out.println();
    }
    static class Pair{
        int num;
        int count;
        Pair(int num,int count){
            this.num=num;
            this.count=count;
        }
    }
}
