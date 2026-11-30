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
    public TreeNode deleteNode(TreeNode root, int key) {
        if(root==null){
            return root;
        }

        if(root.val==key){
            if(root.left==null && root.right==null)return null;
            else if(root.left!=null && root.right!=null){
                TreeNode temp=root.right;
                if(temp.left!=null){
                    TreeNode prev=null;
                    while(temp.left!=null){
                        prev=temp;
                        temp=temp.left;
                    }
                    root.val=temp.val;
                    prev.left=temp.right;
                    return root;
                }
                else{
                    temp.left=root.left;
                    return temp;
                }
            }
            else if(root.right!=null)return root.right;
            else return root.left;
        }
        else if(root.val>key){
           root.left=deleteNode(root.left,key);
        }else{
            root.right=deleteNode(root.right,key);
        }
        return root;
    }
}