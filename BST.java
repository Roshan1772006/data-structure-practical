import java.util.*;

public class BST
{
    static class Node
    {
        int data;
        Node left, right;

        Node (int data)
        {
            this.data = data;
            this.left = right = null;

        }
    }
    public static void main(String []args){
        Scanner sc = new Scanner(System.in);
        Node root = null;
        int choice, value;
        
        
        class Tree{
            Node insert(Node root, int data){
                if(root == null){
                    return new Node(data);}
                if (data < root.data){
                    root.left = insert(root.left, data);
                }
                else if(data > root.data){
                    root.right = insert(root.right, data);
                    return root;
                }
                Boolean search(Node root, int key){
                    if(root == null){
                    return false;}
                    if(root.data == key){
                        return true;
                    }
                    else if (key <  root.data){
                        return search(root.left, key);
                    }
                    else{
                        return search(root.right, key);
                    }
                }
                Node findMin(Node root)
                {
                    while (root.left != null)
                    {
                        root = root.left;
                    }
                    return root;
                }
                Node delete(Node root, int key){
                    if(root == null){
                        return null;
                    }
                    if (key < root.data){
                        root.left = delete(root.left, key); 
                    }
                    else if(key > root.data){
                        root.right = delete(root.right, key);
                    }
                    else{
                        if(root.left == null){
                            return root.right;
                        }
                        else if(root.right == null){
                            return root.left;
                        }
                        Node temp = findMin(root.right);
                        root.data = temp.data;
                        root.right = delete(root.right, temp.data);
                    }
                    return root;
                }
                Void display(Node root){
                    if(root != null){
                        display(root.left);
                        System.out.println(root.data+" ");
                        display(root.right);

                    }
                }
            }
                }
                
            }
        }
    }
}