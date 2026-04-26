class Node {
    int data;
    Node left, right;
    int height;

    Node(int data) {
        this.data = data;
        left = right = null;
        height = 1;
    }
}

class TreesMethod {
    Node root;

    TreesMethod() {
        root = null;
    }

    int height(Node N) {
        if (N == null) {
            return 0;
        }
        return N.height;
    }

    int getBalance(Node N) {
        if (N == null) {
            return 0;
        }
        return height(N.left) - height(N.right);
    }

    Node rightRotate(Node y) {
        Node x = y.left;
        Node T2 = x.right;
        x.right = y;
        y.left = T2;
        y.height = Math.max(height(y.left), height(y.right)) + 1;
        x.height = Math.max(height(x.left), height(x.right)) + 1;
        return x;
    }

    Node leftRotate(Node x) {
        Node y = x.right;
        Node T2 = y.left;
        y.left = x;
        x.right = T2;
        x.height = Math.max(height(x.left), height(x.right)) + 1;
        y.height = Math.max(height(y.left), height(y.right)) + 1;
        return y;
    }

    Node insert(Node node, int data) {
        if (node == null) {
            return new Node(data);
        }
        if (data < node.data) {
            node.left = insert(node.left, data);
        } else if (data > node.data) {
            node.right = insert(node.right, data);
        } else {
            return node;
        }
        node.height = 1 + Math.max(height(node.left), height(node.right));
        int balance = getBalance(node);
        if (balance > 1 && data < node.left.data) {
            return rightRotate(node);
        }
        if (balance < -1 && data > node.right.data) {
            return leftRotate(node);
        }
        if (balance > 1 && data > node.left.data) {
            node.left = leftRotate(node.left);
            return rightRotate(node);
        }
        if (balance < -1 && data < node.right.data) {
            node.right = rightRotate(node.right);
            return leftRotate(node);
        }
        return node;
    }

    void inorder(Node root) {
        if (root != null) {
            inorder(root.left);
            System.out.print(root.data + " ");
            inorder(root.right);
        }
    }

    void preorder(Node root) {
        if (root != null) {
            System.out.print(root.data + " ");
            preorder(root.left);
            preorder(root.right);
        }
    }

    void postorder(Node root) {
        if (root != null) {
            postorder(root.left);
            postorder(root.right);
            System.out.print(root.data + " ");
        }
    }
}

public class TreesAVL {
    public static void main(String[] args) {
        TreesMethod T = new TreesMethod();
        T.root = T.insert(T.root, 10);
        T.root = T.insert(T.root, 20);
        T.root = T.insert(T.root, 30);
        T.root = T.insert(T.root, 40);
        T.root = T.insert(T.root, 50);
        T.root = T.insert(T.root, 25);

        System.out.println("Inorder traversal:");
        T.inorder(T.root);
        System.out.println();

        System.out.println("Preorder traversal:");
        T.preorder(T.root);
        System.out.println();

        System.out.println("Postorder traversal:");
        T.postorder(T.root);
        System.out.println();
    }
}