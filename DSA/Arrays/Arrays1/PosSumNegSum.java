package Arrays.Arrays1;
import java.util.*;

class PosSumNegSum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int[] arr = new int[n];
        for (int i=0; i<n; i++){
            arr[i] = sc.nextInt();
        }

        int sumPos = 0;
        int sumNeg = 0;
        
        for (int i=0; i<n; i++){
            if (arr[i] > 0){
                sumPos += arr[i];
            }
            if (arr[i] < 0){
                sumNeg += arr[i];
            }
        }

        System.out.println("Positive Sum is " + sumPos + " and Negative Sum is " + sumNeg);
        sc.close();
    }
}
