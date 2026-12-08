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
    public boolean isSameTree(TreeNode p, TreeNode q) {
        Queue<TreeNode>q1=new LinkedList<>();
        Queue<TreeNode>q2=new LinkedList<>();
        Queue<TreeNode>dq1=new LinkedList<>();
        Queue<TreeNode>dq2=new LinkedList<>();
        if(p==null || q==null){
            return p==q;
        }
        
        q1.add(p);
        dq1.add(p);
        dq2.add(q);
        q2.add(q);
        while(!q1.isEmpty()){
            TreeNode cur=q1.poll();
            if(cur.left!=null){
                dq1.add(cur.left);
                q1.add(cur.left);
            }
            if(cur.left==null){
                dq1.add(cur.left);
            }
            if(cur.right==null){
                dq1.add(cur.right);
            }
            if(cur.right!=null){
                dq1.add(cur.right);
                q1.add(cur.right);

            }
        }
        while(!q2.isEmpty()){
            TreeNode cur=q2.poll();
            if(cur.left!=null){
                dq2.add(cur.left);
                q2.add(cur.left);
            }
            if(cur.left==null){
                dq2.add(cur.left);
            }
            if(cur.right==null){
                dq2.add(cur.right);
            }
            if(cur.right!=null){
                dq2.add(cur.right);
                q2.add(cur.right);

            }
        }
        if(dq1.size()!=dq2.size()){
            return false;
        }
        while(!dq1.isEmpty() && !dq2.isEmpty()){
            TreeNode v1=dq1.poll();
            TreeNode v2=dq2.poll();
            if(v1==null && v2==null){
                continue;
            }
            if(v1==null || v2 ==null){
                return false;
            }
            if(v1.val!=v2.val){
                return false;
            }
        }
        return true;
        
    }
}