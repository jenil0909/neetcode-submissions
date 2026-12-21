
class Solution {

    public List<Integer> postorderTraversal(TreeNode root) {

        List<Integer> ans = new ArrayList<>();
        Stack<TreeNode> s1 = new Stack<>();

        TreeNode node = root;

        while (node != null || !s1.isEmpty()) {

            if (node != null) {
                s1.push(node);
                node = node.left;
            } 
            else {
                TreeNode temp = s1.peek().right;

                if (temp == null) {
                    temp = s1.pop();
                    ans.add(temp.val);

                    while (!s1.isEmpty() && temp == s1.peek().right) {
                        temp = s1.pop();
                        ans.add(temp.val);
                    }
                } 
                else {
                    node = temp;
                }
            }
        }

        return ans;
    }
}
