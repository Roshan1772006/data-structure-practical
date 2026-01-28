import java.util.Scanner;

class Node {
    int key;
    String value;
    Node next;

    Node(int key, String value) {
        this.key = key;
        this.value = value;
        this.next = null;
    }
}

class HashTable {
    private final int SIZE = 10;
    private Node[] table = new Node[SIZE];

    private int hashFunction(int key) {
        return key % SIZE;
    }

    public void insert(int key, String value) {
        int index = hashFunction(key);
        Node head = table[index];
        Node temp = head;
        while (temp != null) {
            if (temp.key == key) {
                temp.value = value;
                System.out.println("Key " + key + " already present. Value updated.");
                return;
            }
            temp = temp.next;
        }
        Node newNode = new Node(key, value);
        newNode.next = head;
        table[index] = newNode;
        System.out.println("Inserted (" + key + ", " + value + ") at index " + index);
    }

    public void display() {
        System.out.println("Hash Table:");
        for (int i = 0; i < SIZE; i++) {
            System.out.print(i + ": ");
            Node temp = table[i];
            if (temp == null) {
                System.out.print("Empty");
            } else {
                while (temp != null) {
                    System.out.print("[" + temp.key + ":" + temp.value + "] -> ");
                    temp = temp.next;
                }
                System.out.print("null");
            }
            System.out.println();
        }
        System.out.println();
    }

    public void search(int key) {
        int index = hashFunction(key);
        Node temp = table[index];
        while (temp != null) {
            if (temp.key == key) {
                System.out.println("Found key '" + key + "' at index " + index + " with value: " + temp.value);
                return;
            }
            temp = temp.next;
        }
        System.out.println("Key '" + key + "' not found.");
    }

    public void delete(int key) {
        int index = hashFunction(key);
        Node temp = table[index];
        Node prev = null;
        while (temp != null) {
            if (temp.key == key) {
                if (prev == null) {
                    table[index] = temp.next;
                } else {
                    prev.next = temp.next;
                }
                System.out.println("Key '" + key + "' deleted from index " + index);
                return;
            }
            prev = temp;
            temp = temp.next;
        }
        System.out.println("Key '" + key + "' not found for deletion.");
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        HashTable ht = new HashTable();

        while (true) {
            System.out.println("1. Insert");
            System.out.println("2. Display");
            System.out.println("3. Search");
            System.out.println("4. Delete");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");
            int ch = sc.nextInt();

            if (ch == 1) {
                System.out.print("Enter key: ");
                int key = sc.nextInt();
                System.out.print("Enter value: ");
                String value = sc.next();
                ht.insert(key, value);
            } else if (ch == 2) {
                ht.display();
            } else if (ch == 3) {
                System.out.print("Enter key to search: ");
                int key = sc.nextInt();
                ht.search(key);
            } else if (ch == 4) {
                System.out.print("Enter key to delete: ");
                int key = sc.nextInt();
                ht.delete(key);
            } else if (ch == 5) {
                break;
            } else {
                System.out.println("Invalid choice!");
            }
        }
    }
}