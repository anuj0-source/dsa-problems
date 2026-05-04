import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<List<Integer>> generate(int numRows) {

        List<List<Integer>> li=new ArrayList<>(numRows);

        for(int i=1; i<=numRows; i++){
            li.add(new ArrayList<>());
        }

        for(int i=0; i<numRows; i++){
            for(int j=0; j<i+1; j++){
                if(j==0 || j==i){
                    li.get(i).add(j,1);
                }
                else{
                    li.get(i).add(j,li.get(i-1).get(j-1)+li.get(i-1).get(j));
                }
            }
        }
        return li;
    }
}
public class PascalTriangle{
    public static void main(String[] args) {
        List<List<Integer>> li=new ArrayList<>();
        Solution s=new Solution();
        int n=10;
        li=s.generate(n);
        System.out.println(li);
    }
}