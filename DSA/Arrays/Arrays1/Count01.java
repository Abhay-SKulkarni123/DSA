package Arrays.Arrays1;
import java.util.*;

public class Count01 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int[] arr = new int[n];
        for (int i=0; i<n; i++){
            arr[i] = sc.nextInt();
        }

        int count0 = 0;
        int count1 = 0;

        for (int i=0; i<n; i++){
            if(arr[i] == 0){
                count0++;
            }
            if (arr[i] == 1){
                count1++;
            }
        }

        System.out.println("Number of 0s is " + count0 + " and Number of 1s is " + count1);
        sc.close();
    }
}
