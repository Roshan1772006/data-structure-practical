import java.util.*;

public class Customerearch {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of customer accounts: ");
        int n = sc.nextInt();

        int[] accounts = new int[n];
        System.out.println("Enter " + n + " customer account IDs:");
        for (int i = 0; i < n; i++)
            accounts[i] = sc.nextInt();

        System.out.print("Enter Customer ID to search: ");
        int target = sc.nextInt();

        // ----- Linear Search -----
        int linear = -1;
        for (int i = 0; i < n; i++) {
            if (accounts[i] == target) {
                linear = i;
                break;
            }
        }

        System.out.println("\nLinear Search:");
        if (linear != -1)
            System.out.println("Customer ID " + target + " found at index " + linear);
        else
            System.out.println("Customer ID " + target + " not found");

        // ----- Binary Search -----
        Arrays.sort(accounts);    // sorting for binary search

        int left = 0, right = n - 1, binary = -1;
        while (left <= right) {
            int mid = (left + right) / 2;

            if (accounts[mid] == target) {
                binary = mid;
                break;
            } else if (accounts[mid] < target)
                left = mid + 1;
            else
                right = mid - 1;
        }

        System.out.println("\nBinary Search:");
        if (binary != -1)
            System.out.println("Customer ID " + target + " found at index " + binary);
        else
            System.out.println("Customer ID " + target + " not found");
    }
}
