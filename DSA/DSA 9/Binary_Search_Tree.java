class Node {
    int data;
    Node left, right;
    public Node(int data) {
        this.data = data;
        left = right = null;
    }
}
class BinarySearchTree {
    Node root = null;
    public Node insert(Node root, int data) {
        if (root == null)
            return new Node(data);
        if (data < root.data)
            root.left = insert(root.left, data);
        else
            root.right = insert(root.right, data);
        return root;
    }
    public void inorder(Node node) {
        if (node != null) {
            inorder(node.left);
            System.out.print(node.data + " ");
            inorder(node.right);
        }
    }
    public void preorder(Node node) {
        if (node != null) {
            System.out.print(node.data + " ");
            preorder(node.left);
            preorder(node.right);
        }
    }
    public void postorder(Node node) {
        if (node != null) {
            postorder(node.left);
            postorder(node.right);
            System.out.print(node.data + " ");
        }
    }
    public void Search(Node root, int key) {
        if (root == null) {
            System.out.println(key + " Not Found");
            return;
        }
        if (root.data == key) {
            System.out.println(key + " Found");
            return;
        }
        if (key < root.data)
            Search(root.left, key);
        else
            Search(root.right, key);
    }
    public int minValue(Node root) {
        Node temp = root;
        while (temp.left != null)
            temp = temp.left;
        return temp.data;
    }
    // ✅ REFLECT (MIRROR)
    public Node reflect(Node root) {
        if (root == null)
            return null;
        Node leftMirror = reflect(root.left);
        Node rightMirror = reflect(root.right);
        root.left = rightMirror;
        root.right = leftMirror;
        return root;
    }
    public Node deleteByVal(Node root, int val) {
        if (root == null)
            return null;
        if (val < root.data) {
            root.left = deleteByVal(root.left, val);
        } else if (val > root.data) {
            root.right = deleteByVal(root.right, val);
        } else {
            if (root.left == null && root.right == null)
                return null;
            else if (root.left == null)
                return root.right;
            else if (roo
                g,t.right == null)
                return root.left;
            int minVal = minValue(root.right);
            root.data = minVal;
            root.right = deleteByVal(root.right, minVal);
        }
        return root;
    }
}

public class Binary_Search_Tree {
    public static void main(String[] args) {
        BinarySearchTree bst = new BinarySearchTree();
        int[] arr = { 18, 12, 24, 6, 15, 20, 30 };
        for (int i : arr) {
            bst.root = bst.insert(bst.root, i);
        }
        System.out.println("Inorder Traversal:");
        bst.inorder(bst.root);
        System.out.println("\nPre Order Traversal:");
        bst.preorder(bst.root);
        System.out.println("\nPost order traversal:");
        bst.postorder(bst.root);
        System.out.println("\n\nReflecting the tree...");
        bst.root = bst.reflect(bst.root);
        System.out.println("Inorder After Reflection:");
        bst.inorder(bst.root);
    }
}
