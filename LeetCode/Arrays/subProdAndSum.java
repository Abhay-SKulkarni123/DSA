// LC 1281 - https://leetcode.com/problems/subtract-the-product-and-sum-of-digits-of-an-integer/

import java.util.*;

class Solution {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int sum = 0;
        int prod = 1;

        while(n > 0){
            int digits = n % 10;
            prod *= digits;
            sum += digits;
            n /= 10;
        }
        System.out.println("Final Answer : " + (prod - sum));
        sc.close();
    }
}