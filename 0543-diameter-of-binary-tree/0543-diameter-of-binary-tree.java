/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    int max=0;
    public int maxdepth(TreeNode root)
    {
        if(root==null)return 0;
        int left=maxdepth(root.left);
        int right=maxdepth(root.right);
        return Math.max(left,right)+1;
    }
    void pre(TreeNode root)
    {
        if(root==null)return;
        int left=maxdepth(root.left);
        int right=maxdepth(root.right);
        if(left+right>max)max=left+right;
        pre(root.left);
        pre(root.right);
    }
    public int diameterOfBinaryTree(TreeNode root) {
        pre(root);
        return max;
    }
}