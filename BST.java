class BST{
    TreeNode root;

    public TreeNode insert(TreeNode root,int value){
        if(root==null)
          return new TreeNode(value);
        if(value<root.val)
          root.left = insert(root.left,value);
        else if(value>root.val)
          root.right = insert(root.right,value);
        return root;
    }

    public void inorder(TreeNode root){
        if(root!=null){
            inorder(root.left);
            System.out.print(root.val+" ");
            inorder(root.right);
        }
    }

    public static void main(String[] args){
        BST tree = new BST();
        tree.root = tree.insert(tree.root,10);
        tree.root = tree.insert(tree.root,30);
        tree.root = tree.insert(tree.root,4);
        tree.root = tree.insert(tree.root,90);
        tree.root = tree.insert(tree.root,5);
        tree.inorder(tree.root);
    }
}

public class TreeNode{
    TreeNode left;
    TreeNode right;
    int val;
    TreeNode(int v){
        val = v;
        left = right = null;
    }
}
