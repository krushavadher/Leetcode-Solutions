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
    class pair{
        TreeNode node;
        int hd;
        int row;

        pair(TreeNode node,int hd,int row){
            this.hd=hd;
            this.node=node;
            this.row=row;
        } 
    }

    public List<List<Integer>> verticalTraversal(TreeNode root) {
        List<List<Integer>> ans=new ArrayList<>();

        Queue<pair> q=new LinkedList<>();

        TreeMap<Integer,TreeMap<Integer,PriorityQueue<Integer>>> map=new TreeMap<>();

        q.add(new pair(root,0,0));

        while(!q.isEmpty()){
            pair p=q.poll();

            int hd=p.hd;
            TreeNode curr=p.node;
            int row=p.row;

           map.putIfAbsent(hd,new TreeMap<>());
           map.get(hd).putIfAbsent(row,new PriorityQueue<>());
           map.get(hd).get(row).add(curr.val);

            if(curr.left!=null){
                q.add(new pair(curr.left,hd-1,row+1));
            }
            if(curr.right!=null){
                q.add(new pair(curr.right,hd+1,row+1));
            }
        }

        for(TreeMap<Integer,PriorityQueue<Integer>> row:map.values()){
            List<Integer> temp=new ArrayList<>();
            for(PriorityQueue<Integer> pq:row.values()){
                while(!pq.isEmpty()){
                    temp.add(pq.poll());
                }
            }
            ans.add(temp);
        }
        return ans;


    }
}