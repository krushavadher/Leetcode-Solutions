/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */
public class Codec {
    String str="";
    // Encodes a tree to a single string.
    public String serialize(TreeNode root) {
        str="";
        pre(root);
        return str;
    }

    void pre(TreeNode root){
        if(root==null){
           str+="null,";
           return;
        }
        str+=String.valueOf(root.val)+",";
        pre(root.left);
        pre(root.right);
    }

    // Decodes your encoded data to tree.
    int idx=0;
    public TreeNode deserialize(String data) {

        String[] arr=data.split(",");
        idx=0;
        return build(arr);

    }
    TreeNode build(String[] arr){

        if(arr[idx].equals("null")){
            idx++;
            return null;
        }

        TreeNode root=new TreeNode(Integer.parseInt(arr[idx]));
        idx++;

        root.left=build(arr);
        root.right=build(arr);

        return root;
    }
}

// Your Codec object will be instantiated and called as such:
// Codec ser = new Codec();
// Codec deser = new Codec();
// TreeNode ans = deser.deserialize(ser.serialize(root));