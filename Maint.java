import java.util.Arrays;
import java.util.Scanner;

class HashTableLinearProbing {
    private int[] table;
    private int size;

    public HashTableLinearProbing(int size) {
        this.size = size;
        table = new int[size];
        Arrays.fill(table, -1);  // -1 means empty
    }

    // Hash function
    private int hashKey(int key) {
        return key % size;
    }

    // Insert a key using linear probing
    public void insert(int key) {
        int index = hashKey(key);
        int start = index;


        do {
            if (table[index] == -1) {
                table[index] = key;
                System.out.println("Key " + key + " inserted at index " + index);
                return;
            }
            // Prevent inserting duplicate key
            // if (table[index] == key) {
            //     System.out.println("Key " + key + " already exists at index " + index);
            //     return;
            // }
            // index = (index + 1) % size;
        } while (index != start);

        System.out.println("Hash table is full. Cannot insert key " + key);
    }

    // Search for a key
    public boolean search(int key) {
        int index = hashKey(key);
        int start = index;

        do {
            if (table[index] == key) {
                System.out.println("Key " + key + " found at index " + index);
                return true;
            }
            if (table[index] == -1) break; // Stop if empty slot found (key not present)
            index = (index + 1) % size;
        } while (index != start);

        System.out.println("Key " + key + " not found.");
        return false;
    }

    // Delete a key
    public boolean delete(int key) {
        int index = hashKey(key);
        int start = index;

        do {
            if (table[index] == key) {
                table[index] = -1; 
                System.out.println("Key " + key + " deleted from index " + index);
                return true;
            }
            if (table[index] == -1) break;
            index = (index + 1) % size;
        } while (index != start);

        System.out.println("Key " + key + " not found for deletion.");
        return false;
    }

    // Display hash table contents
    public void display() {
        System.out.println("\nIndex\tKey");
        for (int i = 0; i < size; i++) {
            if (table[i] != -1)
                System.out.println(i + "\t" + table[i]);
            else
                System.out.println(i + "\tEmpty");
        }
    }
}

public class Maint {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter size of hash table: ");
        int size = sc.nextInt();
        HashTableLinearProbing ht = new HashTableLinearProbing(size);

        while (true) {
            System.out.println("\n1. Insert\n2. Search\n3. Delete\n4. Display\n5. Exit");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter key to insert: ");
                    ht.insert(sc.nextInt());
                    break;

                case 2:
                    System.out.print("Enter key to search: ");
                    ht.search(sc.nextInt());
                    break;

                case 3:
                    System.out.print("Enter key to delete: ");
                    ht.delete(sc.nextInt());
                    break;

                case 4:
                    ht.display();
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