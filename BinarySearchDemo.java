import java.util.*;

public class BinarySearchDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] arr = new int[n];

        for(int i = 0; i < n; i++){
            arr[i] = sc.nextInt();
        }

        Arrays.sort(arr);

        System.out.print("Enter number to search: ");
        int key = sc.nextInt();

        int left = 0, right = n - 1;
        boolean found = false;

        while(left <= right){
            int mid = (left + right) / 2;

            if(arr[mid] == key){
                found = true;
                break;
            }
            else if(arr[mid] < key){
                left = mid + 1;
            }
            else{
                right = mid - 1;
            }
        }

        if(found)
            System.out.println("Found");
        else
            System.out.println("Not Found");
    }
}
