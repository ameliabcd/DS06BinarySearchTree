import java.util.ArrayList;
import java.util.List;

import static java.lang.Math.max;

/**
 * Binary Search Tree implementation in Java.
 *
 * @author [Your Name]
 * @date [Current Date]
 */
public class BinarySearchTree {

    private TreeNode root;

    /**
     * Constructor - initializes an empty BST.
     */
    public BinarySearchTree() {
        this.root = null;
    }

    /**
     * Insert a value into the BST.
     * If the value already exists, do not insert it (no duplicates allowed).
     *
     * @param value The value to insert
     */
    public void insert(int value) {
        // TODO: Implement this method
        // Hint: Use a recursive helper method
        if(root==null)
        {
            root=new TreeNode(value);
        }
        else
        {
            this.root=insertHelper(root,value);
        }
    }

    /**
     * Search for a value in the BST.
     *
     * @param value The value to search for
     * @return true if the value exists in the tree, false otherwise
     */
    public boolean search(int value) {
        // TODO: Implement this method
        // Hint: Use recursion and leverage BST property
        return this.searchHelper(root,value);
    }

    /**
     * Delete a value from the BST.
     * If the value doesn't exist, do nothing.
     *
     * @param value The value to delete
     */
    public void delete(int value) {
        // TODO: Implement this method
        // Hint: Handle three cases - leaf, one child, two children
        // For two children, use inorder successor or predecessor
        this.root=deleteHelper(this.getRoot(),value);
    }

    /**
     * Find the minimum value in the BST.
     *
     * @return The minimum value
     * @throws IllegalStateException if the tree is empty
     */
    public int findMin() {
        // TODO: Implement this method
        // Hint: Keep going left!
        TreeNode current=this.getRoot();
        while(current.left!=null)
        {
            current=current.left;
        }
        return current.data;
    }

    /**
     * Find the maximum value in the BST.
     *
     * @return The maximum value
     * @throws IllegalStateException if the tree is empty
     */
    public int findMax() {
        // TODO: Implement this method
        // Hint: Keep going right!
        TreeNode current=this.getRoot();
        while(current.right!=null)
        {
            current=current.right;
        }
        return current.data;
    }

    /**
     * Perform an inorder traversal of the BST.
     *
     * @return A list of values in inorder sequence
     */
    public List inorderTraversal() {
        // TODO: Implement this method
        // Hint: Left -> Root -> Right
        // Should return values in sorted order!
        ArrayList<TreeNode> ans=new ArrayList<>();
        if(this.getRoot()==null)
        {
            return null;
        }
        this.inorderTraversalHelper(this.getRoot(),ans);
        return ans;
    }
    private void inorderTraversalHelper(TreeNode node,ArrayList<TreeNode> tree)
    {
        if(node==null)
        {
            return;
        }
        inorderTraversalHelper(node.left,tree);
        tree.add(node);
        inorderTraversalHelper(node.right,tree);
    }


    /**
     * Perform a preorder traversal of the BST.
     *
     * @return A list of values in preorder sequence
     */
    public List preorderTraversal() {
        // TODO: Implement this method
        // Hint: Root -> Left -> Right
        ArrayList<TreeNode> ans=new ArrayList<>();
        if(this.getRoot()==null)
        {
            return null;
        }
        this.preorderTraversalHelper(this.getRoot(),ans);
        return ans;
    }
    private void preorderTraversalHelper(TreeNode node,ArrayList<TreeNode> tree)
    {
        if(node==null)
        {
            return;
        }
        tree.add(node);
        preorderTraversalHelper(node.left,tree);
        preorderTraversalHelper(node.right,tree);

    }


    /**
     * Perform a postorder traversal of the BST.
     *
     * @return A list of values in postorder sequence
     */
    public List postorderTraversal() {
        // TODO: Implement this method
        // Hint: Left -> Right -> Root
        ArrayList<TreeNode> ans=new ArrayList<>();
        if(this.getRoot()==null)
        {
            return null;
        }
        this.postorderTraversalHelper(this.getRoot(),ans);
        return ans;
    }
    private void postorderTraversalHelper(TreeNode node,ArrayList<TreeNode> tree)
    {
        if(node==null)
        {
            return;
        }
        postorderTraversalHelper(node.left,tree);
        postorderTraversalHelper(node.right,tree);
        tree.add(node);
    }

    /**
     * Calculate the height of the BST.
     * Height is defined as the number of edges on the longest path from root to leaf.
     * An empty tree has height -1, a tree with one node has height 0.
     *
     * @return The height of the tree
     */
    public int height() {
        // TODO: Implement this method
        // Hint: Use recursion - height = 1 + max(left height, right height)
        if(isEmpty())
        {
            return -1;
        }
        return this.heightHelper(this.getRoot());
    }
    private int heightHelper(TreeNode node) {
        // TODO: Implement this method
        // Hint: Use recursion - height = 1 + max(left height, right height)
        int num;
        if(node==null)
        {
            return -1;
        }
        num = 1 + max(heightHelper(node.left), heightHelper(node.right));
        return num;
    }

    /**
     * Count the number of nodes in the BST.
     *
     * @return The number of nodes
     */
    public int size() {
        // TODO: Implement this method
        // Hint: Recursively count nodes
        if(isEmpty())
        {
            return 0;
        }
        //System.out.println(this.inorderTraversal().size());
        return this.inorderTraversal().size();
    }



    /**
     * Check if the BST is empty.
     *
     * @return true if the tree is empty, false otherwise
     */
    public boolean isEmpty() {
        // TODO: Implement this method
        if(this.getRoot()==null)
            return true;
        return false;
    }

    /**
     * Get the root of the tree (for testing purposes).
     *
     * @return The root node
     */
    public TreeNode getRoot() {
        return this.root;
    }

    // ========================================
    // HELPER METHODS
    // You may add private helper methods below
    // ========================================

    // Example helper method structure:
     private TreeNode insertHelper(TreeNode node, int value) {
         if(node==null)
         {
             return new TreeNode(value);
         }
         if(node.data==value)
         {
             return node;
         }

         if(value<node.data)
         {
          node.left=insertHelper(node.left,value);
         }
         if(value>node.data)
         {
             node.right=insertHelper(node.right,value);
         }
         return node;
     }

    private boolean searchHelper(TreeNode node, int value) {
        if(node==null)
        {
            return false;
        }
        if(node.data==value)
        {
            return true;
        }

        if(value<node.data)
        {
            return searchHelper(node.left,value);
        }
        else
        {
            return searchHelper(node.right,value);
        }
    }


    private TreeNode deleteHelper(TreeNode node, int value) {
        if(node==null) //nothing to delete
        {
            return null;
        }

        if(value<node.data) //too small
        {
            node.left=deleteHelper(node.left,value);
        }
        if(value>node.data) //too big
        {
            node.right=deleteHelper(node.right,value);
        }
        else if(value==node.data) //find the value
        {
            if(node.left==null&&node.right==null) //no children
            {
                return null;
            }
            if(node.left!=null && node.right!=null) //two children
            {
                TreeNode rightnode=node.right;
                while(rightnode.left!=null)
                {
                    rightnode=rightnode.left;
                }
                node.data= rightnode.data;
                node.right=deleteHelper(node.right,rightnode.data);
            }
            else //one children
            {
                if(node.left!=null)
                {
                    return node.left;
                }
                else
                {
                    return node.right;
                }
            }
        }

        return node;
    }


}