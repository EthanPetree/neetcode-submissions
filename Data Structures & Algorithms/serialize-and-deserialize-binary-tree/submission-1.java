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

public class Codec {
    private StringBuilder sb = new StringBuilder();
    private int index = 0;

    // Encodes a tree to a single string.
    public String serialize(TreeNode root) {
        dfs(root);

        return sb.toString();
    }

    public void dfs(TreeNode root){
        if(root == null){
            sb.append("N,");
            return;
        }

        sb.append(root.val);
        sb.append(",");
        
        dfs(root.left);
        dfs(root.right);
    }

    // Decodes your encoded data to tree.
    public TreeNode deserialize(String data) {
        return rdfs(data);
    }

    public TreeNode rdfs(String data){
        if(data.charAt(index) == 'N') {
            index += 2;
            return null;
        }

        int start = index;
        while(data.charAt(index) != ','){
            index++;
        }

        TreeNode root = new TreeNode(Integer.valueOf(data.substring(start, index)));
        index++;

        root.left = rdfs(data);
        root.right = rdfs(data);

        return root;
    }
}
