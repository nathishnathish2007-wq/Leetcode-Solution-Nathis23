class Solution {
   
    public boolean isValidBST(TreeNode root) {
        if(root==null)return true;
        TreeNode pre=null;
        Stack<TreeNode>stack=new Stack<>();
        while(root!=null || !stack.isEmpty()){
            while(root!=null){
                stack.push(root);
                root=root.left;
            }
            root=stack.pop();
            if(pre!=null && root.val<=pre.val)return false;
            pre=root;
            root=root.right;
        }
        return true;
    } 
}