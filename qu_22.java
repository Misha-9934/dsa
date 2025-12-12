class TreeNode { 
    int data; 
    TreeNode left, right; 
    TreeNode(int item) { 
        data = item; 
        left = right = null; 
    } 
} 
public class qu_22 { 
    TreeNode root; 
    void inorder(TreeNode node) { 
        if (node == null) 
            return; 
        inorder(node.left); 
        System.out.print(node.data + " "); 
        inorder(node.right); 
    } 
    void preorder(TreeNode node) { 
        if (node == null) 
            return; 
        System.out.print(node.data + " "); 
        preorder(node.left); 
        preorder(node.right); 
    } 
    void postorder(TreeNode node) { 
        if (node == null) 
            return; 
        postorder(node.left); 
        postorder(node.right); 
        System.out.print(node.data + " "); 
    } 
    
    public static void main(String[] args) { 
        qu_22 tree = new qu_22();
        tree.root = new TreeNode(1); 
        tree.root.left = new TreeNode(2); 
        tree.root.right = new TreeNode(3); 
        tree.root.left.left = new TreeNode(4); 
        tree.root.left.right = new TreeNode(5); 
        
        System.out.print("In-order traversal: "); 
        tree.inorder(tree.root); 
        System.out.print("\nPre-order traversal: "); 
        tree.preorder(tree.root); 
        System.out.print("\nPost-order traversal: "); 
        tree.postorder(tree.root); 
    } 
}