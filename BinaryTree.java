
import java.util.*;
public class BinaryTree{
    static TreeNode root = null;
static public class TreeNode{
   TreeNode left,right;
   int val;
   TreeNode(int v){
     val = v;
     left = right = null;
   }
}
    public static void insert(int value){
        if(root==null){
          root = new TreeNode(value);
          return;
        }
        Queue<TreeNode>q = new LinkedList<>();

        q.offer(root);
        while(!q.isEmpty()){
            TreeNode node = q.poll();
            if(node.left==null){
              node.left = new TreeNode(value);
              return;
            }
            if(node.right==null){
              node.right= new TreeNode(value);
              return;
            }
            q.offer(node.left);
            q.offer(node.right);
        }

    }

    public static void inorder(TreeNode root){
        if(root!=null){
            inorder(root.left);
            System.out.print(root.val+" ");
            inorder(root.right);
        }
    }

    public static void main(String[] args) {
       insert(19);
       insert(89);
       insert(3);
       insert(34);
       insert(23);
       inorder(root);   
    }
}

