import java.util.Scanner;
public class CustomerSearch{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number of customer account");
        int n = sc.nextInt();
        int [] account = new int [n];
        System.out.println("Enter "+n+" customer account IDs");
        for(int i =0 ; i<n ; i++){
            account[i]=sc.nextInt();
        }


        System.out.println("Enter Customer ID to search: ");
        int targetID = sc.nextInt();


        System.out.println("Linear Search");
        int linearResult = -1;
        for (int i=0 ; i<n ;i++){
            if(account[i] == targetID){
                linearResult = i;
                break;
            }
        }
        if(linearResult != -1){
            System.out.println("Customer ID "+targetID+" found at index "+linearResult);
        }
        else{
            System.out.println("Customer ID "+targetID+" not found") ;
        }
      

        
        for(int i=0; i<n ; i++){
            for(int j=0 ; j<n-1;j++){
                if(account[i] < account[j]){
                    int temp = account[i];
                    account[i] = account[j];
                    account[j]=temp;
                }
            }
        }
        System.out.println("Binary search");
        int left = 0 , right = n-1;
        int BinaryResult = -1;
        while (left<=right){
            int mid = (left+right)/2;
            if(account[mid]== targetID){
                BinaryResult=mid;
                break;
            }
            else if(account[mid]<targetID){
                left = mid+1;
            }
            else{
                right = mid-1;
            }
        }
        if(BinaryResult != -1){
            System.out.println("Customer ID "+targetID+" found at index "+BinaryResult);
        }
        else{
            System.out.println("Customer ID "+targetID+" not found") ;
        }

    }
}