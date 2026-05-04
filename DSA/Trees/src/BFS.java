import java.util.LinkedList;
import java.util.Queue;

public class BFS {
    public static void main(String[] args) {
        TreeNode a=new TreeNode(1);
        TreeNode b=new TreeNode(2);
        TreeNode c=new TreeNode(3);
        TreeNode d=new TreeNode(4);
        TreeNode e=new TreeNode(5);
        TreeNode f=new TreeNode(6);
        TreeNode g=new TreeNode(7);
        TreeNode h=new TreeNode(8);
        TreeNode i=new TreeNode(9);
        TreeNode j=new TreeNode(0);

        a.left=b;
        a.right=c;
        b.left=d;
        b.right=e;
        c.left=f;
        c.right=g;
        g.left=h;
        g.right=i;
        i.left=j;

        bfs(a);

//        printNthLevel(a,1,0);
        System.out.println();
        int levelOfTree=level(a);
        System.out.println("Level of tree: "+levelOfTree);

        for (int k = 0; k <= levelOfTree; k++) {
            printNthLevel(a,k,0);
            System.out.println();
        }
    }

    static void bfs(TreeNode root){
        if(root == null) return;
        Queue<TreeNode> q=new LinkedList<>();

        q.add(root);

        while (!q.isEmpty()){

            TreeNode node=q.poll();
            System.out.print(node.data+" ");

            if(node.left != null) q.add(node.left);
            if(node.right != null) q.add(node.right);

        }
        System.out.println();
    }

    static void printNthLevel(TreeNode root,int n,int currLevel){
        if(root == null || n < 0) return;

        if(currLevel == n){
            System.out.print(root.data+ " ");
            return;
        }

        printNthLevel(root.left,n,currLevel+1);
        printNthLevel(root.right,n,currLevel+1);
    }

    static int level(TreeNode root){
        if(root == null) return 0;

        return 1 + Math.max(level(root.left),level(root.right));

    }
}
