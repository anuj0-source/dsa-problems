class Solution {
    public int compress(char[] chars) {
        int count;
        String res="";
        int i=0; int j=1;

        while(i < chars.length ){
            count=0;
            while(j<chars.length && chars[i]==chars[j]){
                count++;
                j++;
            }
            if(count==0) res+=chars[i];
            else res+=chars[i]+""+count;
            i=j;
            j++;
        }

        chars=res.toCharArray();
        for(char ele:chars){
            System.out.print(ele+" ");
        }
        System.out.println();
        return chars.length;
    }
}
public class CompressString {
    public static void main(String[] args) {
        Solution s=new Solution();
        char[] ch={'a','a','b','b'};
        int res=s.compress(ch);
        System.out.println(res);
    }
}