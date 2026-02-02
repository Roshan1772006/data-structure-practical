import java.util.Scanner;

class Node {
    int key;
    String value;
    Node next; // for chaining

    Node(int key, String value) {
        this.key = key;
        this.value = value;
        this.next = null;
    }
}

class HashTable {
    final int SIZE = 10; // fixed size
    Node[] table = new Node[SIZE];

    // Simple hash function using division
    // Use floorMod to ensure non-negative indices for negative keys as well
    int hashFunc(int k) {
        return Math.floorMod(k, SIZE);
    }

    // Insert new key-value
    void insert(int key, String value) {
        int idx = hashFunc(key);
        Node head = table[idx];
        Node cur = head;
        // check duplicate key
        while (cur != null) {
            if (cur.key == key) {
                // overwrite value
                cur.value = value;
                System.out.println("Key "+key+" already present. Value updated.");
                return;
            }
            cur = cur.next;
        }
        Node newNode = new Node(key, value);
        newNode.next = head;
        table[idx] = newNode;
        System.out.println("Inserted "+key+","+value+" at "+idx);
    }

    void search(int key) {
        int idx = hashFunc(key);
        Node temp = table[idx];
        while (temp != null) {
            if (temp.key == key) {
                System.out.println("Found value: "+temp.value+" at "+idx);
                return;
            }
            temp = temp.next;
        }
        System.out.println("Not found");
    }

    void delete(int key) {
        int idx = hashFunc(key);
        Node cur = table[idx], prev = null;
        while (cur != null) {
            if (cur.key == key) {
                if (prev == null) table[idx] = cur.next;
                else prev.next = cur.next;
                System.out.println("deleted "+key+" at "+idx);
                return;
            }
            prev = cur;
            cur = cur.next;
        }
        System.out.println("not found so not deleted");
    }

    void display() {
        System.out.println("Hash table:");
        for (int i = 0; i < SIZE; i++) {
            System.out.print(i+": ");
            Node n = table[i];
            if (n == null) System.out.print("empty");
            while (n != null) {
                System.out.print("["+n.key+","+n.value+"] -> ");
                n = n.next;
            }
            System.out.println();
        }
    }
}

public class HashTableApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        HashTable h = new HashTable();
        // simple menu loop for testing hash table
        while (true) {
            System.out.println("1 Insert 2 Display 3 Search 4 Delete 5 Exit");
            // read a full line and parse integer to avoid Scanner token issues
            if (!sc.hasNextLine()) break;
            String opLine = sc.nextLine().trim();
            if (opLine.isEmpty()) continue;
            int op;
            try {
                op = Integer.parseInt(opLine);
            } catch (NumberFormatException ex) {
                System.out.println("Invalid choice. Enter a number 1-5.");
                continue;
            }

            switch (op) {
                case 1:
                    System.out.print("key: ");
                    if (!sc.hasNextLine()) {
                        System.out.println();
                        break;
                    }
                    String kLine = sc.nextLine().trim();
                    int k;
                    try {
                        k = Integer.parseInt(kLine);
                    } catch (NumberFormatException ex) {
                        System.out.println("Invalid key. Must be an integer.");
                        break;
                    }
                    System.out.print("value: ");
                    String v = sc.hasNextLine() ? sc.nextLine() : "";
                    h.insert(k, v);
                    break;
                case 2:
                    h.display();
                    break;
                case 3:
                    System.out.print("search key: ");
                    if (!sc.hasNextLine()) {
                        System.out.println();
                        break;
                    }
                    try {
                        int sk = Integer.parseInt(sc.nextLine().trim());
                        h.search(sk);
                    } catch (NumberFormatException ex) {
                        System.out.println("Invalid key. Must be an integer.");
                    }
                    break;
                case 4:
                    System.out.print("delete key: ");
                    if (!sc.hasNextLine()) {
                        System.out.println();
                        break;
                    }
                    try {
                        int dk = Integer.parseInt(sc.nextLine().trim());
                        h.delete(dk);
                    } catch (NumberFormatException ex) {
                        System.out.println("Invalid key. Must be an integer.");
                    }
                    break;
                case 5:
                    System.out.println("bye");
                    sc.close();
                    return;
                default:
                    System.out.println("Please choose a number between 1 and 5.");
            }
        }
    }
}
