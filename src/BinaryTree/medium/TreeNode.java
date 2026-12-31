// 114. Flatten Binary Tree to Linked List

package BinaryTree.medium;

public class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;

    TreeNode() {
    }

    TreeNode(int val) {
        this.val = val;
    }

    TreeNode(int val, TreeNode left, TreeNode right) {
        this.val = val;
        this.left = left;
        this.right = right;
    }
}

class Flatten {
    TreeNode flatten(TreeNode root) {
        if(root == null){
            return null;
        }    
        
        TreeNode leftNode = flatten(root.left);
        TreeNode rightNode = flatten(root.right);

        if(leftNode != null){
            root.right = leftNode;

            TreeNode curr = leftNode;

            while(curr.right != null){
                curr = curr.right;
            }

            curr.right = rightNode;
        } else {
            root.right = rightNode;
        }


        root.left = null;

        return root;
    }

    public static void main(String[] args) {
        TreeNode root = new TreeNode(1);
        TreeNode treeNode2 = new TreeNode(2);
        TreeNode treeNode3 = new TreeNode(3);
        TreeNode treeNode4 = new TreeNode(4);
        TreeNode treeNode5 = new TreeNode(5);
        TreeNode treeNode6 = new TreeNode(6);

        root.left = treeNode2;
        root.right = treeNode5;

        treeNode2.left = treeNode3;
        treeNode2.right = treeNode4;

        treeNode5.left = null;
        treeNode5.right = treeNode6;
        
        treeNode6.left = null;
        treeNode6.right = null;

        Flatten fl = new Flatten();

        TreeNode result = fl.flatten(root);

        while(result != null){
            System.out.println(result.val);
            result = result.right;
        }

    }
}
