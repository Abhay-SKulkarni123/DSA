package Arrays.Arrays1;
import java.util.*;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int[] arr = new int[n];
        for (int i=0; i<n; i++){
            arr[i] = sc.nextInt();
        }

        int target = sc.nextInt();
        boolean found = false;

        sc.close();

        for (int i=0; i<n; i++){
            if (arr[i] == target){
                System.out.println("Target Found at index " + i);
                found = true;
                return;
            }              
        }

        if (!found){
            System.out.println("Target Not Found.");
        }        
    }
}