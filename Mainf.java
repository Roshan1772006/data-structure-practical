import java.util.*;
class BST {
    static class Node {
        int data;
        Node left, right;
        Node(int data) { this.data = data; }
    }

    Node insert(Node root, int data) {
        if (root == null) return new Node(data);
        if (data < root.data)
            root.left = insert(root.left, data);
        else if (data > root.data)
            root.right = insert(root.right, data);
        // duplicate not inserted
        return root;
    }

    Node findMin(Node root) {
        while (root.left != null) root = root.left;
        return root;
    }

    Node delete(Node root, int key) {
        if (root == null) return null;
        if (key < root.data)
            root.left = delete(root.left, key);
        else if (key > root.data)
            root.right = delete(root.right, key);
        else {
            // node found
            if (root.left == null) return root.right;
            else if (root.right == null) return root.left;
            Node temp = findMin(root.right);
            root.data = temp.data;
            root.right = delete(root.right, temp.data);
        }
        return root;
    }

    boolean search(Node root, int key) {
        if (root == null) return false;
        if (root.data == key) return true;
        else if (key < root.data) return search(root.left, key);
        else return search(root.right, key);
    }

    void display(Node root) {
        if (root != null) {
            display(root.left);
            System.out.print(root.data + " ");
            display(root.right);
        }
    }
}

public class Mainf 
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        BST bst = new BST();
        BST.Node root = null;
        while (true) {
            System.out.println("=== BST Operations ===");
            System.out.println("1. Insert Node 2. Delete Node 3. Search Node 4. Display Tree 5. Exit");
            System.out.print("Enter your choice: ");
            int ch = sc.nextInt();
            if (ch == 1) {
                System.out.print("Enter value to insert: ");
                int val = sc.nextInt();
                root = bst.insert(root, val);
                System.out.println("Node inserted successfully.");
            } 
            else if (ch == 2) {
                System.out.print("Enter value to delete: ");
                int val = sc.nextInt();
                root = bst.delete(root, val);
                System.out.println("Node deleted.");
            } 
            else if (ch == 3) {
                System.out.print("Enter value to search: ");
                int val = sc.nextInt();
                boolean found = bst.search(root, val);
                if (found)
                    System.out.println("Node found in the tree.");
                else
                    System.out.println("Node not found.");
            } 
            else if (ch == 4) {
                System.out.print("Tree elements: ");
                bst.display(root);
                System.out.println();
            } 
            else if (ch == 5) {
                System.out.println("Exiting...");
                break;
            } 
            else {
                System.out.println("Invalid choice! Try again.");
            }
        }
    }
}