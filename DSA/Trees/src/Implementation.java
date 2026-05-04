import com.sun.source.tree.Tree;

public class Implementation {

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
        print(a);

        System.out.println();
        System.out.println("sum of tree nodes: "+sum(a));

        System.out.println("Product of nodes of tree: "+product(a));

        System.out.println("Max node in tree: "+max(a));
        System.out.println("Min node in tree: "+min(a));

        System.out.println("Size of tree: "+size(a));
        System.out.println("Level of tree: "+ level(a));

    }
    static void print(TreeNode root){
        if(root == null) return;

        System.out.print(root.data+" ");
        print(root.left);
        print(root.right);
    }

    static int sum(TreeNode root){
        if(root == null) return 0;

        return root.data + sum(root.left) + sum(root.right);
    }

    static int product(TreeNode root){
        if(root == null) return 1;
        if(root.data == 0) return product(root.left) * product(root.right);

        else return root.data * product(root.left) * product(root.right);
    }

    static int max(TreeNode root){
        if(root == null) return Integer.MIN_VALUE;

        return Math.max(root.data,Math.max(max(root.left),max(root.right)));
    }

    static int min(TreeNode root){
        if(root == null) return Integer.MAX_VALUE;

        return Math.min(root.data,Math.min(min(root.left),min(root.right)));
    }

    static int size(TreeNode root){
        if(root == null) return 0;

        return 1 + size(root.left) + size(root.right);
    }

    static int level(TreeNode root){
        if(root == null) return 0;

        return 1 + Math.max(level(root.left),level(root.right));
    }

}
