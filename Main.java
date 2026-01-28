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

// HashTable class
class HashTable {
    private static final int SIZE = 10;
    private Node[] table;

    public HashTable() {
        table = new Node[SIZE];
    }

    // Hash function
    private int hashFunction(int key) {
        return key % SIZE;
    }

    // Insert key-value pair
    public void insert(int key, String value) {
        int index = hashFunction(key);
        Node newNode = new Node(key, value);
        Node head = table[index];

        // If no chain exists, directly insert
        if (head == null) {
            table[index] = newNode;
            System.out.println("Inserted (" + key + ", " + value + ") at index " + index);
            return;
        }

        // Traverse to check duplicates or append at end
        Node temp = head;
        Node prev = null;

        while (temp != null) {
            if (temp.key == key) {
                temp.value = value; // Update value
                System.out.println("Key " + key + " already exists. Value updated to: " + value);
                return;
            }
            prev = temp;
            temp = temp.next;
        }

        // Append new node
        prev.next = newNode;
        System.out.println("Inserted (" + key + ", " + value + ") at index " + index);
    }

    // Search key
    public void search(int key) {
        int index = hashFunction(key);
        Node temp = table[index];

        while (temp != null) {
            if (temp.key == key) {
                System.out.println("Found key " + key + " at index " + index + " with value: " + temp.value);
                return;
            }
            temp = temp.next;
        }
        System.out.println("Key " + key + " not found.");
    }

    // Delete key
    public void delete(int key) {
        int index = hashFunction(key);
        Node temp = table[index];
        Node prev = null;

        while (temp != null) {
            if (temp.key == key) {
                if (prev == null)
                    table[index] = temp.next;
                else
                    prev.next = temp.next;

                System.out.println("Key " + key + " deleted from index " + index);
                return;
            }
            prev = temp;
            temp = temp.next;
        }

        System.out.println("Key " + key + " not found for deletion.");
    }

    // Display hash table
    public void display() {
        System.out.println("\nHash Table:");
        for (int i = 0; i < SIZE; i++) {
            System.out.print(i + ": ");
            Node temp = table[i];

            if (temp == null) {
                System.out.println("Empty");
                continue;
            }

            while (temp != null) {
                System.out.print("[" + temp.key + ":" + temp.value + "] -> ");
                temp = temp.next;
            }
            System.out.println("null");
        }
    }
}

// Main class
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        HashTable ht = new HashTable();
        int choice;

        while (true) {
            System.out.println("\n1. Insert\n2. Display\n3. Search\n4. Delete\n5. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter key: ");
                    int key = sc.nextInt();
                    sc.nextLine(); // consume newline
                    System.out.print("Enter value: ");
                    String value = sc.nextLine();
                    ht.insert(key, value);
                    break;

                case 2:
                    ht.display();
                    break;

                case 3:
                    System.out.print("Enter key to search: ");
                    ht.search(sc.nextInt());
                    break;

                case 4:
                    System.out.print("Enter key to delete: ");
                    ht.delete(sc.nextInt());
                    break;

                case 5:
                    System.out.println("Exiting...");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
